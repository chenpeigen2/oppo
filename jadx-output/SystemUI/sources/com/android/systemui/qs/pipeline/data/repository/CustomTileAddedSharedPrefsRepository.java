package com.android.systemui.qs.pipeline.data.repository;

import android.content.ComponentName;
import android.content.SharedPreferences;
import com.android.systemui.settings.UserFileManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CustomTileAddedSharedPrefsRepository implements CustomTileAddedRepository {
    public static final Companion Companion = new Companion();
    private static final String TILES = "tiles_prefs";
    private static final String VERSION_KEY = "version";
    private final UserFileManager userFileManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public CustomTileAddedSharedPrefsRepository(UserFileManager userFileManager) {
        this.userFileManager = userFileManager;
    }

    public final SharedPreferences getSharedPreferences(int i) {
        return this.userFileManager.getSharedPreferences(TILES, 0, i);
    }

    public final int getVersion(int i) {
        return this.userFileManager.getSharedPreferences(TILES, 0, i).getInt(VERSION_KEY, 1);
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository
    public boolean isTileAdded(ComponentName componentName, int i) {
        return getSharedPreferences(i).getBoolean(componentName.flattenToString(), false);
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository
    public void removeNonCurrentTiles(List<ComponentName> list, int i) {
        SharedPreferences sharedPreferences = getSharedPreferences(i);
        Map<String, ?> all = sharedPreferences.getAll();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (StringsKt__StringsKt.contains((CharSequence) entry.getKey(), (CharSequence) "/", false) && (entry.getValue() instanceof Boolean)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        List<ComponentName> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ComponentName) it.next()).flattenToString());
        }
        Set setMinus = SetsKt___SetsKt.minus(setKeySet, (Iterable) CollectionsKt___CollectionsKt.toSet(arrayList));
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Iterator it2 = setMinus.iterator();
        while (it2.hasNext()) {
            editorEdit.putBoolean((String) it2.next(), false);
        }
        editorEdit.apply();
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository
    public void removeTilesForPackage(String str, int i) {
        SharedPreferences sharedPreferences = getSharedPreferences(i);
        Map<String, ?> all = sharedPreferences.getAll();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (StringsKt__StringsKt.contains((CharSequence) entry.getKey(), (CharSequence) "/", false) && (entry.getValue() instanceof Boolean)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString((String) it.next());
            if (componentNameUnflattenFromString != null) {
                arrayList.add(componentNameUnflattenFromString);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (Intrinsics.areEqual(((ComponentName) obj).getPackageName(), str)) {
                arrayList2.add(obj);
            }
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            editorEdit.putBoolean(((ComponentName) obj2).flattenToString(), false);
        }
        editorEdit.apply();
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository
    public void setTileAdded(ComponentName componentName, int i, boolean z) {
        getSharedPreferences(i).edit().putBoolean(componentName.flattenToString(), z).apply();
    }
}
