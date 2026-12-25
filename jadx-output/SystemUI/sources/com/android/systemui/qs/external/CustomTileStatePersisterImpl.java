package com.android.systemui.qs.external;

import android.content.Context;
import android.content.SharedPreferences;
import android.service.quicksettings.Tile;
import android.util.Log;
import com.android.systemui.qs.external.TileServiceKey;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CustomTileStatePersisterImpl implements CustomTileStatePersister {
    public static final Companion Companion = new Companion();
    private static final String FILE_NAME = "custom_tiles_state";
    private final SharedPreferences sharedPreferences;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public CustomTileStatePersisterImpl(Context context) {
        this.sharedPreferences = context.getSharedPreferences(FILE_NAME, 0);
    }

    @Override // com.android.systemui.qs.external.CustomTileStatePersister
    public /* bridge */ /* synthetic */ Locale getPrevLocale() {
        return super.getPrevLocale();
    }

    @Override // com.android.systemui.qs.external.CustomTileStatePersister
    public void persistState(TileServiceKey tileServiceKey, Tile tile) {
        this.sharedPreferences.edit().putString(tileServiceKey.toString(), CustomTileStatePersisterKt.writeToString(tile)).apply();
    }

    @Override // com.android.systemui.qs.external.CustomTileStatePersister
    public Tile readState(TileServiceKey tileServiceKey) {
        String string = this.sharedPreferences.getString(tileServiceKey.toString(), null);
        if (string == null) {
            return null;
        }
        try {
            return CustomTileStatePersisterKt.readTileFromString(string);
        } catch (JSONException e) {
            Log.e("TileServicePersistence", "Bad saved state: ".concat(string), e);
            return null;
        }
    }

    @Override // com.android.systemui.qs.external.CustomTileStatePersister
    public void removeState(TileServiceKey tileServiceKey) {
        this.sharedPreferences.edit().remove(tileServiceKey.toString()).apply();
    }

    @Override // com.android.systemui.qs.external.CustomTileStatePersister
    public void removeStateForPackageAndUser(String str, int i) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Set<String> setKeySet = this.sharedPreferences.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str2 = (String) obj;
            TileServiceKey.Companion companion = TileServiceKey.Companion;
            str2.getClass();
            TileServiceKey tileServiceKeyFromStringKey = companion.fromStringKey(str2);
            if (Intrinsics.areEqual(tileServiceKeyFromStringKey.getComponentName().getPackageName(), str) && tileServiceKeyFromStringKey.getUser() == i) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            editorEdit.remove(((String) obj2).toString());
        }
        editorEdit.apply();
    }
}
