package com.auditive.app;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class RecentlyPlayedActivity extends Activity {
    private Adapter adapter;
    private volatile boolean dead;
    private float dp;
    private TextView empty;
    private ListView list;
    private TextView subtitle;
    private static final int BG = Color.parseColor("#0D0D10");
    private static final int CARD = Color.parseColor("#17171C");
    private static final int ACCENT = Color.parseColor("#C9FB00");
    private static final int TEXT = Color.parseColor("#F2F2F5");
    private static final int SUB = Color.parseColor("#9A9AA6");
    private final ArrayList<Item> items = new ArrayList<>();
    private final ExecutorService pool = Executors.newFixedThreadPool(3);
    private final LruCache<String, Bitmap> cache = new LruCache<>(80);

    private static final class Item {
        String art;
        String artist;
        String title;
        long ts;
        String vid;

        private Item() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int px(int i) {
        return (int) ((i * this.dp) + 0.5f);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.dp = getResources().getDisplayMetrics().density;
        try {
            getWindow().setStatusBarColor(BG);
            getWindow().setNavigationBarColor(BG);
        } catch (Throwable th) {
        }
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(BG);
        linearLayout.setFitsSystemWindows(true);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(px(8), px(12), px(20), px(8));
        TextView textView = new TextView(this);
        textView.setText("‹");
        textView.setTextColor(TEXT);
        textView.setTextSize(34.0f);
        textView.setGravity(17);
        textView.setPadding(px(12), 0, px(14), px(4));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.auditive.app.RecentlyPlayedActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RecentlyPlayedActivity.this.finish();
            }
        });
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        TextView textView2 = new TextView(this);
        textView2.setText("Recently Played");
        textView2.setTextColor(TEXT);
        textView2.setTextSize(24.0f);
        textView2.setTypeface(Typeface.DEFAULT_BOLD);
        linearLayout3.addView(textView2);
        this.subtitle = new TextView(this);
        this.subtitle.setText("Loading…");
        this.subtitle.setTextColor(SUB);
        this.subtitle.setTextSize(13.0f);
        linearLayout3.addView(this.subtitle);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        this.list = new ListView(this);
        this.list.setDivider(new ColorDrawable(0));
        this.list.setDividerHeight(px(8));
        this.list.setSelector(new ColorDrawable(0));
        this.list.setCacheColorHint(0);
        this.list.setClipToPadding(false);
        this.list.setPadding(px(12), px(4), px(12), px(24));
        this.list.setVerticalScrollBarEnabled(false);
        this.adapter = new Adapter();
        this.list.setAdapter((BaseAdapter) this.adapter);
        this.list.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.auditive.app.RecentlyPlayedActivity.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                RecentlyPlayedActivity.this.play(i);
            }
        });
        linearLayout.addView(this.list, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.empty = new TextView(this);
        this.empty.setText("Nothing played yet.\nStart a song and it will show up here.");
        this.empty.setTextColor(SUB);
        this.empty.setTextSize(15.0f);
        this.empty.setGravity(17);
        this.empty.setPadding(px(32), px(64), px(32), px(32));
        this.empty.setVisibility(8);
        linearLayout.addView(this.empty, new LinearLayout.LayoutParams(-1, -2));
        setContentView(linearLayout);
        load();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.adapter != null) {
            load();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.dead = true;
        try {
            this.pool.shutdownNow();
        } catch (Throwable th) {
        }
        super.onDestroy();
    }

    private void load() {
        new Thread(new Runnable() { // from class: com.auditive.app.RecentlyPlayedActivity.3
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                final ArrayList arrayListQuery = RecentlyPlayedActivity.this.query();
                if (!RecentlyPlayedActivity.this.dead) {
                    RecentlyPlayedActivity.this.runOnUiThread(new Runnable() { // from class: com.auditive.app.RecentlyPlayedActivity.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            String str;
                            if (!RecentlyPlayedActivity.this.dead) {
                                RecentlyPlayedActivity.this.items.clear();
                                RecentlyPlayedActivity.this.items.addAll(arrayListQuery);
                                RecentlyPlayedActivity.this.adapter.notifyDataSetChanged();
                                boolean zIsEmpty = RecentlyPlayedActivity.this.items.isEmpty();
                                RecentlyPlayedActivity.this.empty.setVisibility(zIsEmpty ? 0 : 8);
                                RecentlyPlayedActivity.this.list.setVisibility(zIsEmpty ? 8 : 0);
                                TextView textView = RecentlyPlayedActivity.this.subtitle;
                                if (zIsEmpty) {
                                    str = "No history yet";
                                } else {
                                    str = RecentlyPlayedActivity.this.items.size() + (RecentlyPlayedActivity.this.items.size() == 1 ? " track" : " tracks") + " · newest first";
                                }
                                textView.setText(str);
                            }
                        }
                    });
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<Item> query() throws Throwable {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseOpenDatabase;
        ArrayList<Item> arrayList = new ArrayList<>();
        SQLiteDatabase sQLiteDatabase = null;
        Cursor cursor = null;
        try {
            try {
                File databasePath = getDatabasePath("auditive.db");
                if (databasePath == null || !databasePath.exists()) {
                    if (0 != 0) {
                        try {
                            cursor.close();
                        } catch (Throwable th) {
                        }
                    }
                    if (0 != 0) {
                        try {
                            sQLiteDatabase.close();
                        } catch (Throwable th2) {
                        }
                    }
                } else {
                    try {
                        sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(databasePath.getPath(), null, 1);
                    } catch (Throwable th3) {
                        sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(databasePath.getPath(), null, 0);
                    }
                    try {
                        cursorRawQuery = sQLiteDatabaseOpenDatabase.rawQuery("SELECT title, artist, artworkUrl, videoId, lastPlayedAtMillis FROM song_play_stats WHERE lastPlayedAtMillis > 0 ORDER BY lastPlayedAtMillis DESC LIMIT 300", null);
                        while (cursorRawQuery.moveToNext()) {
                            try {
                                Item item = new Item();
                                item.title = cursorRawQuery.getString(0);
                                item.artist = cursorRawQuery.getString(1);
                                item.art = cursorRawQuery.isNull(2) ? null : cursorRawQuery.getString(2);
                                item.vid = cursorRawQuery.isNull(3) ? null : cursorRawQuery.getString(3);
                                item.ts = cursorRawQuery.getLong(4);
                                arrayList.add(item);
                            } catch (Throwable th4) {
                                th = th4;
                                if (cursorRawQuery != null) {
                                    try {
                                        cursorRawQuery.close();
                                    } catch (Throwable th5) {
                                    }
                                }
                                if (sQLiteDatabaseOpenDatabase == null) {
                                    throw th;
                                }
                                try {
                                    sQLiteDatabaseOpenDatabase.close();
                                    throw th;
                                } catch (Throwable th6) {
                                    throw th;
                                }
                            }
                        }
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Throwable th7) {
                            }
                        }
                        if (sQLiteDatabaseOpenDatabase != null) {
                            try {
                                sQLiteDatabaseOpenDatabase.close();
                            } catch (Throwable th8) {
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        cursorRawQuery = null;
                    }
                }
            } catch (Throwable th10) {
                cursorRawQuery = null;
                sQLiteDatabaseOpenDatabase = null;
            }
            return arrayList;
        } catch (Throwable th11) {
            th = th11;
            cursorRawQuery = null;
            sQLiteDatabaseOpenDatabase = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void play(int i) {
        if (i >= 0) {
            try {
                if (i < this.items.size()) {
                    Item item = this.items.get(i);
                    if (item.vid == null || item.vid.trim().length() == 0) {
                        Toast.makeText(this, "This track can't be replayed from history", 0).show();
                    } else {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://music.youtube.com/watch?v=" + Uri.encode(item.vid.trim())));
                        intent.setClassName(getPackageName(), "com.auditive.app.MainActivity");
                        startActivity(intent);
                        finish();
                    }
                }
            } catch (Throwable th) {
                Toast.makeText(this, "Couldn't start playback", 0).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String ago(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        long j2 = (jCurrentTimeMillis >= 0 ? jCurrentTimeMillis : 0L) / 60000;
        if (j2 < 1) {
            return "Just now";
        }
        if (j2 < 60) {
            return j2 + "m ago";
        }
        long j3 = j2 / 60;
        if (j3 < 24) {
            return j3 + "h ago";
        }
        long j4 = j3 / 24;
        if (j4 == 1) {
            return "Yesterday";
        }
        if (j4 < 7) {
            return j4 + "d ago";
        }
        return DateFormat.getDateInstance(2).format(new Date(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadArt(final ImageView imageView, final String str) {
        imageView.setTag(str);
        imageView.setImageDrawable(null);
        if (str != null && str.length() != 0) {
            Bitmap bitmap = this.cache.get(str);
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
            } else {
                try {
                    this.pool.execute(new Runnable() { // from class: com.auditive.app.RecentlyPlayedActivity.4
                        @Override // java.lang.Runnable
                        public void run() throws Throwable {
                            Throwable th;
                            InputStream inputStream;
                            HttpURLConnection httpURLConnection;
                            InputStream inputStream2;
                            HttpURLConnection httpURLConnection2;
                            final Bitmap bitmap2;
                            try {
                                httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                                try {
                                    httpURLConnection2.setConnectTimeout(8000);
                                    httpURLConnection2.setReadTimeout(8000);
                                    inputStream2 = httpURLConnection2.getInputStream();
                                    try {
                                        try {
                                            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream2);
                                            if (bitmapDecodeStream != null) {
                                                int iPx = RecentlyPlayedActivity.this.px(56) * 2;
                                                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, iPx, iPx, true);
                                                if (bitmapCreateScaledBitmap != bitmapDecodeStream) {
                                                    try {
                                                        bitmapDecodeStream.recycle();
                                                    } catch (Throwable th2) {
                                                        bitmap2 = bitmapCreateScaledBitmap;
                                                        if (inputStream2 != null) {
                                                            try {
                                                                inputStream2.close();
                                                            } catch (Throwable th3) {
                                                            }
                                                        }
                                                        if (httpURLConnection2 != null) {
                                                            try {
                                                                httpURLConnection2.disconnect();
                                                            } catch (Throwable th4) {
                                                            }
                                                        }
                                                    }
                                                }
                                                bitmap2 = bitmapCreateScaledBitmap;
                                            } else {
                                                bitmap2 = null;
                                            }
                                            if (inputStream2 != null) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Throwable th5) {
                                                }
                                            }
                                            if (httpURLConnection2 != null) {
                                                try {
                                                    httpURLConnection2.disconnect();
                                                } catch (Throwable th6) {
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            bitmap2 = null;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        inputStream = inputStream2;
                                        httpURLConnection = httpURLConnection2;
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Throwable th9) {
                                            }
                                        }
                                        if (httpURLConnection != null) {
                                            try {
                                                httpURLConnection.disconnect();
                                                throw th;
                                            } catch (Throwable th10) {
                                                throw th;
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th11) {
                                    inputStream2 = null;
                                    bitmap2 = null;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                inputStream = null;
                                httpURLConnection = null;
                            }
                            if (bitmap2 != null && !RecentlyPlayedActivity.this.dead) {
                                RecentlyPlayedActivity.this.cache.put(str, bitmap2);
                                imageView.post(new Runnable() { // from class: com.auditive.app.RecentlyPlayedActivity.4.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (str.equals(imageView.getTag())) {
                                            imageView.setImageBitmap(bitmap2);
                                        }
                                    }
                                });
                            }
                        }
                    });
                } catch (Throwable th) {
                }
            }
        }
    }

    private final class Adapter extends BaseAdapter {
        private Adapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return RecentlyPlayedActivity.this.items.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return RecentlyPlayedActivity.this.items.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            LinearLayout linearLayout;
            if (view == null) {
                LinearLayout linearLayout2 = new LinearLayout(RecentlyPlayedActivity.this);
                linearLayout2.setOrientation(0);
                linearLayout2.setGravity(16);
                linearLayout2.setPadding(RecentlyPlayedActivity.this.px(10), RecentlyPlayedActivity.this.px(10), RecentlyPlayedActivity.this.px(14), RecentlyPlayedActivity.this.px(10));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(RecentlyPlayedActivity.CARD);
                gradientDrawable.setCornerRadius(RecentlyPlayedActivity.this.px(16));
                linearLayout2.setBackground(gradientDrawable);
                ImageView imageView = new ImageView(RecentlyPlayedActivity.this);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(Color.parseColor("#26262E"));
                gradientDrawable2.setCornerRadius(RecentlyPlayedActivity.this.px(12));
                imageView.setBackground(gradientDrawable2);
                imageView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.auditive.app.RecentlyPlayedActivity.Adapter.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view2, Outline outline) {
                        outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), RecentlyPlayedActivity.this.px(12));
                    }
                });
                imageView.setClipToOutline(true);
                linearLayout2.addView(imageView, new LinearLayout.LayoutParams(RecentlyPlayedActivity.this.px(56), RecentlyPlayedActivity.this.px(56)));
                LinearLayout linearLayout3 = new LinearLayout(RecentlyPlayedActivity.this);
                linearLayout3.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams.leftMargin = RecentlyPlayedActivity.this.px(14);
                layoutParams.rightMargin = RecentlyPlayedActivity.this.px(8);
                TextView textView = new TextView(RecentlyPlayedActivity.this);
                textView.setTextColor(RecentlyPlayedActivity.TEXT);
                textView.setTextSize(16.0f);
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout3.addView(textView);
                TextView textView2 = new TextView(RecentlyPlayedActivity.this);
                textView2.setTextColor(RecentlyPlayedActivity.SUB);
                textView2.setTextSize(13.0f);
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout3.addView(textView2);
                linearLayout2.addView(linearLayout3, layoutParams);
                TextView textView3 = new TextView(RecentlyPlayedActivity.this);
                textView3.setText("▶");
                textView3.setTextColor(RecentlyPlayedActivity.ACCENT);
                textView3.setTextSize(16.0f);
                textView3.setGravity(17);
                linearLayout2.addView(textView3, new LinearLayout.LayoutParams(-2, -2));
                linearLayout2.setTag(new Object[]{imageView, textView, textView2});
                linearLayout = linearLayout2;
            } else {
                linearLayout = (LinearLayout) view;
            }
            Object[] objArr = (Object[]) linearLayout.getTag();
            ImageView imageView2 = (ImageView) objArr[0];
            TextView textView4 = (TextView) objArr[1];
            TextView textView5 = (TextView) objArr[2];
            Item item = (Item) RecentlyPlayedActivity.this.items.get(i);
            textView4.setText(item.title == null ? "Unknown title" : item.title);
            textView5.setText(((item.artist == null || item.artist.length() == 0) ? "Unknown artist" : item.artist) + " · " + RecentlyPlayedActivity.ago(item.ts));
            RecentlyPlayedActivity.this.loadArt(imageView2, item.art);
            return linearLayout;
        }
    }
}
