package com.auditive.app;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class AiFilter {
    private static final Pattern AI = Pattern.compile("(?i)(\\bai[\\s_-]*(generated|cover|covers|voice|version|remix|song|songs|music|made|vocal|vocals|track|tracks|artist|band|singer)\\b|\\((ai|a\\.i\\.)\\)|\\[(ai|a\\.i\\.)\\]|\\(ai[\\s_-]|\\[ai[\\s_-]|(generated|created|made|produced|composed|written|sung|performed)\\s+(by|with|using)\\s+(an\\s+)?(ai|a\\.i\\.|artificial|suno|udio)|\\bsuno\\b|\\budio\\b|artificial\\s+intelligence|\\bai\\s+slop\\b|\\bmusicgen\\b|\\bnot\\s+real\\s+artist\\b)");

    private AiFilter() {
    }

    public static boolean isAi(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return AI.matcher(String.valueOf(obj)).find();
        } catch (Throwable th) {
            return false;
        }
    }

    public static List f(List list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (int i = 0; i < list.size(); i++) {
                        Object obj = list.get(i);
                        if (!isAi(obj)) {
                            arrayList.add(obj);
                        }
                    }
                    return arrayList;
                }
                return list;
            } catch (Throwable th) {
                return list;
            }
        }
        return list;
    }
}
