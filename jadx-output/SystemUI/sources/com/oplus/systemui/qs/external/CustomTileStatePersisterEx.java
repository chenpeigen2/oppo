package com.oplus.systemui.qs.external;

import android.content.Context;
import android.content.SharedPreferences;
import android.service.quicksettings.Tile;
import com.android.systemui.qs.external.CustomTileStatePersister;
import com.android.systemui.qs.external.CustomTileStatePersisterImpl;
import com.android.systemui.qs.external.TileServiceKey;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CustomTileStatePersisterEx implements CustomTileStatePersister {
    public static final Companion Companion = new Companion();
    private static final String FILE_NAME = "custom_tiles_state_ex";
    private static final String LOCALE = "locale";
    private final Context context;
    private final CustomTileStatePersisterImpl originImpl;
    private Locale prevLocale;
    private final SharedPreferences sharedPreferences;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public CustomTileStatePersisterEx(Context context, CustomTileStatePersisterImpl customTileStatePersisterImpl) {
        this.context = context;
        this.originImpl = customTileStatePersisterImpl;
        this.sharedPreferences = context.getSharedPreferences(FILE_NAME, 0);
    }

    @Override // com.android.systemui.qs.external.CustomTileStatePersister
    public Locale getPrevLocale() {
        return this.prevLocale;
    }

    @Override // com.android.systemui.qs.external.CustomTileStatePersister
    public void persistState(TileServiceKey tileServiceKey, Tile tile) {
        this.originImpl.persistState(tileServiceKey, tile);
        Companion companion = Companion;
        Context context = this.context;
        companion.getClass();
        new JSONObject().put(LOCALE, context.getResources().getConfiguration().locale.toLanguageTag()).toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.qs.external.CustomTileStatePersister
    public Tile readState(TileServiceKey tileServiceKey) {
        Locale localeM10817constructorimpl;
        Companion companion = Companion;
        String string = this.sharedPreferences.getString(tileServiceKey.toString(), null);
        companion.getClass();
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                companion.getClass();
                localeM10817constructorimpl = Result.m10817constructorimpl(Locale.forLanguageTag(jSONObject.has(LOCALE) ? jSONObject.getString(LOCALE) : null));
            } catch (Throwable th) {
                localeM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            locale = localeM10817constructorimpl instanceof Result.Failure ? null : localeM10817constructorimpl;
        }
        this.prevLocale = locale;
        return this.originImpl.readState(tileServiceKey);
    }

    @Override // com.android.systemui.qs.external.CustomTileStatePersister
    public void removeState(TileServiceKey tileServiceKey) {
        this.originImpl.removeState(tileServiceKey);
        this.sharedPreferences.edit().remove(tileServiceKey.toString()).apply();
    }

    @Override // com.android.systemui.qs.external.CustomTileStatePersister
    public void removeStateForPackageAndUser(String str, int i) {
        this.originImpl.removeStateForPackageAndUser(str, i);
    }
}
