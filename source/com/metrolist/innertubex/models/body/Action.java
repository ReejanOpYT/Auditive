package com.metrolist.innertubex.models.body;

import java.util.LinkedHashMap;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class Action {
    public static final Action INSTANCE = new Action();

    private Action() {
    }

    public final JsonObject addPlaylistAction(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new JsonObject(linkedHashMap);
    }

    public final JsonObject addVideoAction(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new JsonObject(linkedHashMap);
    }

    public final JsonObject moveVideoAction(String str, String str2) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new JsonObject(linkedHashMap);
    }

    public final JsonObject removeCustomThumbnailAction() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new JsonObject(linkedHashMap);
    }

    public final JsonObject removeVideoAction(String str, String str2) {
        str.getClass();
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new JsonObject(linkedHashMap);
    }

    public final JsonObject renamePlaylistAction(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new JsonObject(linkedHashMap);
    }

    public final JsonObject setCustomThumbnailAction(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        return new JsonObject(linkedHashMap);
    }

    public final JsonObject setPlaylistDescriptionAction(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new JsonObject(linkedHashMap);
    }
}
