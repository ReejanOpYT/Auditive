.class public final Lcom/auditive/app/island/IslandOverlay;
.super Ljava/lang/Object;


# static fields
.field static artC:Landroid/widget/ImageView;

.field static artE:Landroid/widget/ImageView;

.field static artistV:Landroid/widget/TextView;

.field static asked:Z

.field static compactG:Landroid/view/View;

.field static compactH:I

.field static cutout:Z

.field static cutoutKnown:Z

.field static dragging:Z

.field static durMs:J

.field static expanded:Z

.field static expandedAt:J

.field static expandedG:Landroid/view/View;

.field static handler:Landroid/os/Handler;

.field static lastBmp:Landroid/graphics/Bitmap;

.field static lastPlaying:I

.field static lastTitle:Ljava/lang/String;

.field static lp:Landroid/view/WindowManager$LayoutParams;

.field static pausedSince:J

.field static phase:I

.field static playBtn:Landroid/widget/ImageView;

.field static prog:Landroid/widget/ProgressBar;

.field static root:Landroid/view/View;

.field static stateC:Landroid/widget/ImageView;

.field static svc:Lcom/auditive/app/playback/MusicPlaybackService;

.field static tickR:Ljava/lang/Runnable;

.field static timeCur:Landroid/widget/TextView;

.field static timeTotal:Landroid/widget/TextView;

.field static tint:I

.field static titleV:Landroid/widget/TextView;

.field static vol:Landroid/widget/SeekBar;

.field static wm:Landroid/view/WindowManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, -0x1

    sput v0, Lcom/auditive/app/island/IslandOverlay;->lastPlaying:I

    const v0, -0xd4d4d5

    sput v0, Lcom/auditive/app/island/IslandOverlay;->tint:I

    return-void
.end method

.method static applyBg(Landroid/view/View;)V
    .locals 3

    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/GradientDrawable;

    sget-boolean v1, Lcom/auditive/app/island/IslandOverlay;->expanded:Z

    if-eqz v1, :cond_0

    sget v1, Lcom/auditive/app/island/IslandOverlay;->tint:I

    goto :goto_0

    :cond_0
    const/high16 v1, -0x1000000

    :goto_0
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-void
.end method

.method static applyMode()V
    .locals 4

    sget-object v0, Lcom/auditive/app/island/IslandOverlay;->root:Landroid/view/View;

    if-nez v0, :cond_0

    return-void

    :cond_0
    :try_start_0
    sget-boolean v1, Lcom/auditive/app/island/IslandOverlay;->expanded:Z

    sget-object v2, Lcom/auditive/app/island/IslandOverlay;->compactG:Landroid/view/View;

    sget-object v3, Lcom/auditive/app/island/IslandOverlay;->expandedG:Landroid/view/View;

    if-eqz v1, :cond_1

    const/16 v1, 0x8

    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    const/4 v1, 0x0

    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    const/16 v1, 0x8

    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    :goto_0
    invoke-static {v0}, Lcom/auditive/app/island/IslandOverlay;->applyBg(Landroid/view/View;)V

    invoke-static {}, Lcom/auditive/app/island/IslandOverlay;->sizeFor()V

    sget-object v1, Lcom/auditive/app/island/IslandOverlay;->wm:Landroid/view/WindowManager;

    sget-object v2, Lcom/auditive/app/island/IslandOverlay;->lp:Landroid/view/WindowManager$LayoutParams;

    invoke-interface {v1, v0, v2}, Landroid/view/WindowManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-void
.end method

.method static askPerm(Landroid/content/Context;)V
    .locals 5

    sget-boolean v0, Lcom/auditive/app/island/IslandOverlay;->asked:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    sput-boolean v0, Lcom/auditive/app/island/IslandOverlay;->asked:Z

    :try_start_0
    const-string v0, "island_prefs"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v2, "asked"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v3

    if-nez v3, :cond_1

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const/4 v3, 0x1

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    const-string v0, "Allow \"Display over other apps\" for Auditive to show the Dynamic Island"

    invoke-static {p0, v0, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.settings.action.MANAGE_OVERLAY_PERMISSION"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v1, "package:"

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_1
    return-void
.end method

.method static build(Lcom/auditive/app/playback/MusicPlaybackService;)V
    .locals 9

    const-string v0, "window"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->wm:Landroid/view/WindowManager;

    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0d051f

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    const v2, 0x7f0a02f8

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->compactG:Landroid/view/View;

    const v2, 0x7f0a02fa

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->expandedG:Landroid/view/View;

    const v2, 0x7f0a02f9

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->artC:Landroid/widget/ImageView;

    const v2, 0x7f0a02fb

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->artE:Landroid/widget/ImageView;

    const v2, 0x7f0a0302

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->stateC:Landroid/widget/ImageView;

    const v2, 0x7f0a0300

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->playBtn:Landroid/widget/ImageView;

    const v2, 0x7f0a02fc

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->titleV:Landroid/widget/TextView;

    const v2, 0x7f0a02fd

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->artistV:Landroid/widget/TextView;

    const v2, 0x7f0a02fe

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ProgressBar;

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->prog:Landroid/widget/ProgressBar;

    const v2, 0x7f0a0303

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->timeCur:Landroid/widget/TextView;

    const v2, 0x7f0a0304

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->timeTotal:Landroid/widget/TextView;

    const v2, 0x7f0a0305

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/SeekBar;

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->vol:Landroid/widget/SeekBar;

    new-instance v3, Lcom/auditive/app/island/IslandOverlay$Seek;

    const/4 v4, 0x1

    invoke-direct {v3, v4}, Lcom/auditive/app/island/IslandOverlay$Seek;-><init>(I)V

    invoke-virtual {v2, v3}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    const-string v3, "audio"

    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/media/AudioManager;

    const/4 v4, 0x3

    invoke-virtual {v3, v4}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    move-result v5

    invoke-virtual {v2, v5}, Landroid/widget/SeekBar;->setMax(I)V

    invoke-virtual {v3, v4}, Landroid/media/AudioManager;->getStreamVolume(I)I

    move-result v5

    invoke-virtual {v2, v5}, Landroid/widget/SeekBar;->setProgress(I)V

    sget-object v2, Lcom/auditive/app/island/IslandOverlay;->prog:Landroid/widget/ProgressBar;

    check-cast v2, Landroid/widget/SeekBar;

    new-instance v3, Lcom/auditive/app/island/IslandOverlay$Seek;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, Lcom/auditive/app/island/IslandOverlay$Seek;-><init>(I)V

    invoke-virtual {v2, v3}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    new-instance v2, Lcom/auditive/app/island/IslandOverlay$Click;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, Lcom/auditive/app/island/IslandOverlay$Click;-><init>(I)V

    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v2, 0x7f0a02ff

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    new-instance v3, Lcom/auditive/app/island/IslandOverlay$Click;

    const/4 v4, 0x1

    invoke-direct {v3, v4}, Lcom/auditive/app/island/IslandOverlay$Click;-><init>(I)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget-object v2, Lcom/auditive/app/island/IslandOverlay;->playBtn:Landroid/widget/ImageView;

    new-instance v3, Lcom/auditive/app/island/IslandOverlay$Click;

    const/4 v4, 0x2

    invoke-direct {v3, v4}, Lcom/auditive/app/island/IslandOverlay$Click;-><init>(I)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget-object v2, Lcom/auditive/app/island/IslandOverlay;->stateC:Landroid/widget/ImageView;

    new-instance v3, Lcom/auditive/app/island/IslandOverlay$Click;

    const/4 v4, 0x2

    invoke-direct {v3, v4}, Lcom/auditive/app/island/IslandOverlay$Click;-><init>(I)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v2, 0x7f0a0301

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    new-instance v3, Lcom/auditive/app/island/IslandOverlay$Click;

    const/4 v4, 0x3

    invoke-direct {v3, v4}, Lcom/auditive/app/island/IslandOverlay$Click;-><init>(I)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const-string v2, "isl_stop"

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    move-result-object v2

    if-eqz v2, :skip_stop

    new-instance v3, Lcom/auditive/app/island/IslandOverlay$Click;

    const/4 v4, 0x4

    invoke-direct {v3, v4}, Lcom/auditive/app/island/IslandOverlay$Click;-><init>(I)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :skip_stop
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v2

    const-string v3, "status_bar_height"

    const-string v4, "dimen"

    const-string v5, "android"

    invoke-virtual {v2, v3, v4, v5}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v4

    :cond_0
    const/4 v2, 0x4

    invoke-static {p0, v2}, Lcom/auditive/app/island/IslandOverlay;->dp(Landroid/content/Context;I)I

    move-result v2

    sub-int/2addr v4, v2

    const/16 v2, 0x1a

    invoke-static {p0, v2}, Lcom/auditive/app/island/IslandOverlay;->dp(Landroid/content/Context;I)I

    move-result v2

    if-ge v4, v2, :cond_1

    move v4, v2

    :cond_1
    sput v4, Lcom/auditive/app/island/IslandOverlay;->compactH:I

    new-instance v2, Landroid/view/WindowManager$LayoutParams;

    invoke-direct {v2}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    const/16 v3, 0x7f6

    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->type:I

    const/16 v3, 0x328

    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->flags:I

    const/4 v3, -0x3

    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->format:I

    const/16 v3, 0x31

    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->gravity:I

    const/4 v3, 0x1

    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->layoutInDisplayCutoutMode:I

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->lp:Landroid/view/WindowManager$LayoutParams;

    const/4 v3, 0x0

    sput-boolean v3, Lcom/auditive/app/island/IslandOverlay;->expanded:Z

    const/4 v3, 0x0

    sput-object v3, Lcom/auditive/app/island/IslandOverlay;->lastTitle:Ljava/lang/String;

    sput-object v3, Lcom/auditive/app/island/IslandOverlay;->lastBmp:Landroid/graphics/Bitmap;

    const/4 v3, -0x1

    sput v3, Lcom/auditive/app/island/IslandOverlay;->lastPlaying:I

    invoke-static {}, Lcom/auditive/app/island/IslandOverlay;->sizeFor()V

    invoke-static {v1}, Lcom/auditive/app/island/IslandOverlay;->applyBg(Landroid/view/View;)V

    invoke-interface {v0, v1, v2}, Landroid/view/WindowManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sput-object v1, Lcom/auditive/app/island/IslandOverlay;->root:Landroid/view/View;

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Landroid/view/View;->setAlpha(F)V

    invoke-virtual {v1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v3

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-virtual {v3, v4}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v3

    const-wide/16 v5, 0xdc

    invoke-virtual {v3, v5, v6}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/ViewPropertyAnimator;->start()V

    return-void
.end method

.method public static click(I)V
    .locals 3

    sget-object v0, Lcom/auditive/app/island/IslandOverlay;->svc:Lcom/auditive/app/playback/MusicPlaybackService;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v1

    sput-wide v1, Lcom/auditive/app/island/IslandOverlay;->expandedAt:J

    if-nez p0, :cond_1

    sget-boolean v1, Lcom/auditive/app/island/IslandOverlay;->expanded:Z

    xor-int/lit8 v1, v1, 0x1

    sput-boolean v1, Lcom/auditive/app/island/IslandOverlay;->expanded:Z

    invoke-static {}, Lcom/auditive/app/island/IslandOverlay;->applyMode()V

    return-void

    :cond_1
    const/4 v1, 0x1

    if-ne p0, v1, :cond_2

    const-string v1, "com.auditive.app.playback.PREVIOUS"

    goto :goto_0

    :cond_2
    const/4 v1, 0x2

    if-ne p0, v1, :cond_3

    const-string v1, "com.auditive.app.playback.TOGGLE"

    goto :goto_0

    :cond_3
    const/4 v1, 0x4

    if-ne p0, v1, :cond_4

    const-string v1, "com.auditive.app.playback.STOP"

    goto :goto_0

    :cond_4
    const-string v1, "com.auditive.app.playback.NEXT"

    :goto_0
    :try_start_0
    new-instance v2, Landroid/content/Intent;

    const-class p0, Lcom/auditive/app/playback/MusicPlaybackService;

    invoke-direct {v2, v0, p0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v2, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v0, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-void
.end method

.method static computeTint(Landroid/graphics/Bitmap;)I
    .locals 6

    :try_start_0
    const/16 v0, 0x8

    const/4 v1, 0x1

    invoke-static {p0, v0, v0, v1}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v2

    invoke-static {v2, v1, v1, v1}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v2, v3, v3}, Landroid/graphics/Bitmap;->getPixel(II)I

    move-result v2

    shr-int/lit8 v3, v2, 0x10

    and-int/lit16 v3, v3, 0xff

    shr-int/lit8 v4, v2, 0x8

    and-int/lit16 v4, v4, 0xff

    and-int/lit16 v2, v2, 0xff

    mul-int/lit8 v3, v3, 0x6

    div-int/lit8 v3, v3, 0xa

    mul-int/lit8 v4, v4, 0x6

    div-int/lit8 v4, v4, 0xa

    mul-int/lit8 v2, v2, 0x6

    div-int/lit8 v2, v2, 0xa

    shl-int/lit8 v3, v3, 0x10

    shl-int/lit8 v4, v4, 0x8

    or-int/2addr v3, v4

    or-int/2addr v3, v2

    const/high16 v4, -0x1000000

    or-int/2addr v3, v4

    return v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    const v0, -0xd4d4d5

    return v0
.end method

.method static dp(Landroid/content/Context;I)I
    .locals 2

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    int-to-float v1, p1

    mul-float/2addr v0, v1

    const/high16 v1, 0x3f000000    # 0.5f

    add-float/2addr v0, v1

    float-to-int v0, v0

    return v0
.end method

.method static fmt(J)Ljava/lang/String;
    .locals 6

    const-wide/16 v0, 0x3e8

    div-long/2addr p0, v0

    const-wide/16 v0, 0x0

    cmp-long v2, p0, v0

    if-gez v2, :cond_0

    move-wide p0, v0

    :cond_0
    const-wide/16 v0, 0x3c

    div-long v2, p0, v0

    rem-long/2addr p0, v0

    long-to-int v2, v2

    long-to-int v3, p0

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v5, 0xa

    if-ge v2, v5, :cond_1

    const/16 v0, 0x30

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_1
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v0, 0x3a

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    if-ge v3, v5, :cond_2

    const/16 v0, 0x30

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_2
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static hasCutout()Z
    .locals 5

    sget-boolean v0, Lcom/auditive/app/island/IslandOverlay;->cutoutKnown:Z

    if-eqz v0, :cond_0

    sget-boolean v0, Lcom/auditive/app/island/IslandOverlay;->cutout:Z

    return v0

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-lt v1, v2, :cond_1

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v1

    const-string v2, "config_mainBuiltInDisplayCutout"

    const-string v3, "string"

    const-string v4, "android"

    invoke-virtual {v1, v2, v3, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-eqz v1, :cond_1

    const/4 v0, 0x1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_1
    sput-boolean v0, Lcom/auditive/app/island/IslandOverlay;->cutout:Z

    const/4 v1, 0x1

    sput-boolean v1, Lcom/auditive/app/island/IslandOverlay;->cutoutKnown:Z

    return v0
.end method

.method static isForeground(Landroid/content/Context;)Z
    .locals 2

    :try_start_0
    new-instance v0, Landroid/app/ActivityManager$RunningAppProcessInfo;

    invoke-direct {v0}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    invoke-static {v0}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    iget v0, v0, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    const/16 v1, 0x64

    if-gt v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    const/4 v0, 0x0

    return v0
.end method

.method static refresh(Lcom/auditive/app/playback/MusicPlaybackService;Lbl4;Lcom/auditive/app/playback/PlayableTrack;)V
    .locals 11

    sget-boolean v0, Lcom/auditive/app/island/IslandOverlay;->expanded:Z

    if-eqz v0, :cond_0

    sget-boolean v0, Lcom/auditive/app/island/IslandOverlay;->dragging:Z

    if-nez v0, :cond_0

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v1

    sget-wide v3, Lcom/auditive/app/island/IslandOverlay;->expandedAt:J

    sub-long/2addr v1, v3

    const-wide/16 v3, 0x1f40

    cmp-long v0, v1, v3

    if-ltz v0, :cond_0

    const/4 v0, 0x0

    sput-boolean v0, Lcom/auditive/app/island/IslandOverlay;->expanded:Z

    invoke-static {}, Lcom/auditive/app/island/IslandOverlay;->applyMode()V

    :cond_0
    invoke-virtual {p2}, Lcom/auditive/app/playback/PlayableTrack;->getTitle()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    const-string v0, ""

    :cond_1
    invoke-virtual {p2}, Lcom/auditive/app/playback/PlayableTrack;->getArtist()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_2

    const-string v1, ""

    :cond_2
    sget-object v2, Lcom/auditive/app/island/IslandOverlay;->lastTitle:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->lastTitle:Ljava/lang/String;

    sget-object v2, Lcom/auditive/app/island/IslandOverlay;->titleV:Landroid/widget/TextView;

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    sget-object v2, Lcom/auditive/app/island/IslandOverlay;->artistV:Landroid/widget/TextView;

    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v2, 0x0

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->lastBmp:Landroid/graphics/Bitmap;

    sget-object v3, Lcom/auditive/app/island/IslandOverlay;->artC:Landroid/widget/ImageView;

    invoke-virtual {v3, v2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    sget-object v3, Lcom/auditive/app/island/IslandOverlay;->artE:Landroid/widget/ImageView;

    invoke-virtual {v3, v2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    :cond_3
    iget-object v2, p0, Lcom/auditive/app/playback/MusicPlaybackService;->X:Landroid/graphics/Bitmap;

    if-eqz v2, :cond_4

    sget-object v3, Lcom/auditive/app/island/IslandOverlay;->lastBmp:Landroid/graphics/Bitmap;

    if-eq v2, v3, :cond_4

    sput-object v2, Lcom/auditive/app/island/IslandOverlay;->lastBmp:Landroid/graphics/Bitmap;

    sget-object v3, Lcom/auditive/app/island/IslandOverlay;->artC:Landroid/widget/ImageView;

    invoke-virtual {v3, v2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    sget-object v3, Lcom/auditive/app/island/IslandOverlay;->artE:Landroid/widget/ImageView;

    invoke-virtual {v3, v2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    invoke-static {v2}, Lcom/auditive/app/island/IslandOverlay;->computeTint(Landroid/graphics/Bitmap;)I

    move-result v3

    sput v3, Lcom/auditive/app/island/IslandOverlay;->tint:I

    sget-object v3, Lcom/auditive/app/island/IslandOverlay;->root:Landroid/view/View;

    invoke-static {v3}, Lcom/auditive/app/island/IslandOverlay;->applyBg(Landroid/view/View;)V

    :cond_4
    iget-boolean v2, p1, Lbl4;->g:Z

    sget-object v4, Lcom/auditive/app/island/IslandOverlay;->stateC:Landroid/widget/ImageView;

    if-eqz v2, :cond_6

    sget v5, Lcom/auditive/app/island/IslandOverlay;->phase:I

    add-int/lit8 v5, v5, 0x1

    sput v5, Lcom/auditive/app/island/IslandOverlay;->phase:I

    and-int/lit8 v5, v5, 0x1

    if-eqz v5, :cond_5

    const v5, 0x7f080277

    goto :goto_0

    :cond_5
    const v5, 0x7f080272

    goto :goto_0

    :cond_6
    const v5, 0x7f08026f

    :goto_0
    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setImageResource(I)V

    sget v3, Lcom/auditive/app/island/IslandOverlay;->lastPlaying:I

    if-eq v2, v3, :cond_8

    sput v2, Lcom/auditive/app/island/IslandOverlay;->lastPlaying:I

    sget-object v3, Lcom/auditive/app/island/IslandOverlay;->playBtn:Landroid/widget/ImageView;

    if-eqz v2, :cond_7

    const v5, 0x7f080274

    goto :goto_1

    :cond_7
    const v5, 0x7f080273

    :goto_1
    invoke-virtual {v3, v5}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_8
    iget-wide v2, p1, Lbl4;->k:J

    iget-wide v4, p1, Lbl4;->j:J

    sput-wide v2, Lcom/auditive/app/island/IslandOverlay;->durMs:J

    sget-boolean v6, Lcom/auditive/app/island/IslandOverlay;->dragging:Z

    if-nez v6, :cond_9

    sget-object v6, Lcom/auditive/app/island/IslandOverlay;->timeCur:Landroid/widget/TextView;

    invoke-static {v4, v5}, Lcom/auditive/app/island/IslandOverlay;->fmt(J)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_9
    sget-object v6, Lcom/auditive/app/island/IslandOverlay;->timeTotal:Landroid/widget/TextView;

    invoke-static {v2, v3}, Lcom/auditive/app/island/IslandOverlay;->fmt(J)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-wide/16 v6, 0x0

    cmp-long v8, v2, v6

    if-lez v8, :cond_a

    sget-boolean v8, Lcom/auditive/app/island/IslandOverlay;->dragging:Z

    if-nez v8, :cond_a

    const-wide/16 v6, 0x3e8

    mul-long/2addr v4, v6

    div-long/2addr v4, v2

    long-to-int v4, v4

    sget-object v5, Lcom/auditive/app/island/IslandOverlay;->prog:Landroid/widget/ProgressBar;

    invoke-virtual {v5, v4}, Landroid/widget/ProgressBar;->setProgress(I)V

    :cond_a
    const-string v4, "audio"

    invoke-virtual {p0, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/media/AudioManager;

    const/4 v5, 0x3

    invoke-virtual {v4, v5}, Landroid/media/AudioManager;->getStreamVolume(I)I

    move-result v4

    sget-object v5, Lcom/auditive/app/island/IslandOverlay;->vol:Landroid/widget/SeekBar;

    invoke-virtual {v5, v4}, Landroid/widget/ProgressBar;->setProgress(I)V

    return-void
.end method

.method static removeView()V
    .locals 2

    sget-object v0, Lcom/auditive/app/island/IslandOverlay;->root:Landroid/view/View;

    if-nez v0, :cond_0

    return-void

    :cond_0
    :try_start_0
    sget-object v1, Lcom/auditive/app/island/IslandOverlay;->wm:Landroid/view/WindowManager;

    invoke-interface {v1, v0}, Landroid/view/WindowManager;->removeView(Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    const/4 v0, 0x0

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->root:Landroid/view/View;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->compactG:Landroid/view/View;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->expandedG:Landroid/view/View;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->artC:Landroid/widget/ImageView;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->artE:Landroid/widget/ImageView;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->stateC:Landroid/widget/ImageView;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->playBtn:Landroid/widget/ImageView;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->titleV:Landroid/widget/TextView;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->artistV:Landroid/widget/TextView;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->prog:Landroid/widget/ProgressBar;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->timeCur:Landroid/widget/TextView;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->timeTotal:Landroid/widget/TextView;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->vol:Landroid/widget/SeekBar;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->lastBmp:Landroid/graphics/Bitmap;

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->lastTitle:Ljava/lang/String;

    const/4 v1, -0x1

    sput v1, Lcom/auditive/app/island/IslandOverlay;->lastPlaying:I

    const/4 v1, 0x0

    sput-boolean v1, Lcom/auditive/app/island/IslandOverlay;->dragging:Z

    return-void
.end method

.method public static seekEvent(IIIZ)V
    .locals 8

    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    sput-wide v0, Lcom/auditive/app/island/IslandOverlay;->expandedAt:J

    sget-object v2, Lcom/auditive/app/island/IslandOverlay;->svc:Lcom/auditive/app/playback/MusicPlaybackService;

    if-nez v2, :cond_0

    return-void

    :cond_0
    const/4 v3, 0x1

    if-ne p0, v3, :cond_1

    if-nez p1, :cond_5

    if-eqz p3, :cond_5

    const-string v4, "audio"

    invoke-virtual {v2, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/media/AudioManager;

    const/4 v5, 0x0

    const/4 v6, 0x3

    invoke-virtual {v4, v6, p2, v5}, Landroid/media/AudioManager;->setStreamVolume(III)V

    return-void

    :cond_1
    if-ne p1, v3, :cond_2

    sput-boolean v3, Lcom/auditive/app/island/IslandOverlay;->dragging:Z

    return-void

    :cond_2
    sget-wide v4, Lcom/auditive/app/island/IslandOverlay;->durMs:J

    const-wide/16 v6, 0x0

    cmp-long v0, v4, v6

    if-gtz v0, :cond_3

    const/4 v2, 0x0

    sput-boolean v2, Lcom/auditive/app/island/IslandOverlay;->dragging:Z

    return-void

    :cond_3
    int-to-long v6, p2

    mul-long/2addr v6, v4

    const-wide/16 v4, 0x3e8

    div-long/2addr v6, v4

    if-nez p1, :cond_4

    if-eqz p3, :cond_5

    sget-object v2, Lcom/auditive/app/island/IslandOverlay;->timeCur:Landroid/widget/TextView;

    invoke-static {v6, v7}, Lcom/auditive/app/island/IslandOverlay;->fmt(J)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void

    :cond_4
    const/4 v2, 0x0

    sput-boolean v2, Lcom/auditive/app/island/IslandOverlay;->dragging:Z

    invoke-static {v6, v7}, Lcom/auditive/app/island/IslandOverlay;->seekTo(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_5
    return-void
.end method

.method static seekTo(J)V
    .locals 2

    :try_start_0
    sget-object v0, Lcom/auditive/app/island/IslandOverlay;->svc:Lcom/auditive/app/playback/MusicPlaybackService;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/auditive/app/playback/MusicPlaybackService;->m()Lzk4;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lzk4;->Z0(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_0
    return-void
.end method

.method static sizeFor()V
    .locals 5

    sget-object v0, Lcom/auditive/app/island/IslandOverlay;->lp:Landroid/view/WindowManager$LayoutParams;

    sget-object v1, Lcom/auditive/app/island/IslandOverlay;->svc:Lcom/auditive/app/playback/MusicPlaybackService;

    sget-boolean v2, Lcom/auditive/app/island/IslandOverlay;->expanded:Z

    if-eqz v2, :cond_1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    const/16 v3, 0x18

    invoke-static {v1, v3}, Lcom/auditive/app/island/IslandOverlay;->dp(Landroid/content/Context;I)I

    move-result v3

    sub-int/2addr v2, v3

    const/16 v3, 0x17c

    invoke-static {v1, v3}, Lcom/auditive/app/island/IslandOverlay;->dp(Landroid/content/Context;I)I

    move-result v3

    if-le v2, v3, :cond_0

    move v2, v3

    :cond_0
    iput v2, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    const/4 v2, -0x2

    iput v2, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    const/4 v2, 0x6

    invoke-static {v1, v2}, Lcom/auditive/app/island/IslandOverlay;->dp(Landroid/content/Context;I)I

    move-result v2

    iput v2, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    return-void

    :cond_1
    sget v2, Lcom/auditive/app/island/IslandOverlay;->compactH:I

    mul-int/lit8 v3, v2, 0x4

    iput v3, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    iput v2, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    const/4 v2, 0x2

    invoke-static {v1, v2}, Lcom/auditive/app/island/IslandOverlay;->dp(Landroid/content/Context;I)I

    move-result v2

    iput v2, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    return-void
.end method

.method public static start(Lcom/auditive/app/playback/MusicPlaybackService;)V
    .locals 4

    sput-object p0, Lcom/auditive/app/island/IslandOverlay;->svc:Lcom/auditive/app/playback/MusicPlaybackService;

    sget-object v0, Lcom/auditive/app/island/IslandOverlay;->handler:Landroid/os/Handler;

    if-nez v0, :cond_0

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->handler:Landroid/os/Handler;

    new-instance v1, Lcom/auditive/app/island/IslandOverlay$Tick;

    invoke-direct {v1}, Lcom/auditive/app/island/IslandOverlay$Tick;-><init>()V

    sput-object v1, Lcom/auditive/app/island/IslandOverlay;->tickR:Ljava/lang/Runnable;

    :cond_0
    sget-object v1, Lcom/auditive/app/island/IslandOverlay;->tickR:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const-wide/16 v2, 0x258

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public static stop()V
    .locals 2

    :try_start_0
    sget-object v0, Lcom/auditive/app/island/IslandOverlay;->handler:Landroid/os/Handler;

    sget-object v1, Lcom/auditive/app/island/IslandOverlay;->tickR:Ljava/lang/Runnable;

    if-eqz v0, :cond_0

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    :cond_0
    invoke-static {}, Lcom/auditive/app/island/IslandOverlay;->removeView()V

    const/4 v0, 0x0

    sput-object v0, Lcom/auditive/app/island/IslandOverlay;->svc:Lcom/auditive/app/playback/MusicPlaybackService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-void
.end method

.method public static tick()V
    .locals 5

    :try_start_0
    invoke-static {}, Lcom/auditive/app/island/IslandOverlay;->tick0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    sget-object v0, Lcom/auditive/app/island/IslandOverlay;->svc:Lcom/auditive/app/playback/MusicPlaybackService;

    sget-object v1, Lcom/auditive/app/island/IslandOverlay;->handler:Landroid/os/Handler;

    if-eqz v0, :cond_0

    if-eqz v1, :cond_0

    sget-object v2, Lcom/auditive/app/island/IslandOverlay;->tickR:Ljava/lang/Runnable;

    const-wide/16 v3, 0x1f4

    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void
.end method

.method private static tick0()V
    .locals 12

    sget-object v0, Lcom/auditive/app/island/IslandOverlay;->svc:Lcom/auditive/app/playback/MusicPlaybackService;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Lcom/auditive/app/playback/MusicPlaybackService;->m()Lzk4;

    move-result-object v1

    iget-object v1, v1, Lzk4;->G0:Lrp5;

    iget-object v1, v1, Lrp5;->i:Liu6;

    invoke-virtual {v1}, Liu6;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lbl4;

    iget-object v2, v1, Lbl4;->b:Lcom/auditive/app/playback/PlayableTrack;

    iget-boolean v3, v1, Lbl4;->g:Z

    const/4 v4, 0x0

    if-eqz v2, :cond_4

    invoke-static {}, Lcom/auditive/app/island/IslandOverlay;->hasCutout()Z

    move-result v5

    invoke-static {v0}, Lcom/auditive/app/island/IslandOverlay;->isForeground(Landroid/content/Context;)Z

    move-result v5

    if-nez v5, :cond_3

    invoke-static {v0}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    if-eqz v3, :cond_1

    const-wide/16 v8, 0x0

    sput-wide v8, Lcom/auditive/app/island/IslandOverlay;->pausedSince:J

    const/4 v4, 0x1

    goto :goto_0

    :cond_1
    sget-wide v8, Lcom/auditive/app/island/IslandOverlay;->pausedSince:J

    const-wide/16 v10, 0x0

    cmp-long v5, v8, v10

    if-nez v5, :cond_2

    sput-wide v6, Lcom/auditive/app/island/IslandOverlay;->pausedSince:J

    move-wide v8, v6

    :cond_2
    sub-long/2addr v6, v8

    const-wide/16 v10, 0x1f40

    cmp-long v5, v6, v10

    if-gez v5, :cond_4

    const/4 v4, 0x1

    goto :goto_0

    :cond_3
    if-eqz v3, :cond_4

    invoke-static {v0}, Lcom/auditive/app/island/IslandOverlay;->askPerm(Landroid/content/Context;)V

    :cond_4
    :goto_0
    if-nez v4, :cond_5

    invoke-static {}, Lcom/auditive/app/island/IslandOverlay;->removeView()V

    const/4 v5, 0x0

    sput-boolean v5, Lcom/auditive/app/island/IslandOverlay;->expanded:Z

    return-void

    :cond_5
    sget-object v5, Lcom/auditive/app/island/IslandOverlay;->root:Landroid/view/View;

    if-nez v5, :cond_6

    invoke-static {v0}, Lcom/auditive/app/island/IslandOverlay;->build(Lcom/auditive/app/playback/MusicPlaybackService;)V

    :cond_6
    invoke-static {v0, v1, v2}, Lcom/auditive/app/island/IslandOverlay;->refresh(Lcom/auditive/app/playback/MusicPlaybackService;Lbl4;Lcom/auditive/app/playback/PlayableTrack;)V

    return-void
.end method
