package com.oplus.pantanal.seedling.lifecycle;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.util.Logger;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ISeedlingCardLifecycle {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = "ISeedlingCardLifecycle";
    }

    void onCardCreate(Context context, SeedlingCard seedlingCard);

    void onDestroy(Context context, SeedlingCard seedlingCard);

    void onHide(Context context, SeedlingCard seedlingCard);

    default void onHostChange(Context context, SeedlingCard seedlingCard, JSONObject jSONObject) {
        Logger.INSTANCE.d("ISeedlingCardLifecycle", "onHostChange card:" + seedlingCard);
    }

    void onShow(Context context, SeedlingCard seedlingCard);

    default void onSizeChanged(Context context, SeedlingCard seedlingCard, int i, int i2) {
        Logger.INSTANCE.d("ISeedlingCardLifecycle", MutableVectorKt$$ExternalSyntheticOutline0.m("onSizeChanged oldSize:", i, i2, ", newSize:", "."));
    }

    void onSubscribed(Context context, SeedlingCard seedlingCard);

    void onUnSubscribed(Context context, SeedlingCard seedlingCard);

    void onUpdateData(Context context, SeedlingCard seedlingCard, Bundle bundle);
}
