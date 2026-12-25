package com.oplus.systemui.keyguard.data.personalise.observer;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DarkerMixObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    private static final String KEY_DRAK_MIX_RATIO = "key_keyguard_dark_mix_ratio";
    private static final String TAG = "DarkerMixObserver";
    private final Context context;
    public float data = 0.1f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final float getDefaultData() {
            return AodFeatureOption.INSTANCE.getSFirstApiLevel() < 36 ? 0.2f : 0.1f;
        }

        public final float getDarkMixRatio(Context context) {
            return MultiUserContentHelper.Companion.getSystemFloatValue(context, DarkerMixObserver.KEY_DRAK_MIX_RATIO, getDefaultData(), KeyguardUpdateMonitor.getCurrentUser());
        }

        public final void saveDarkMixRatio(Context context, float f, float f2) {
            float f3 = AodFeatureOption.INSTANCE.getSFirstApiLevel() < 36 ? f : f2;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("saveDarkMixRatio: oldRatio=", f, ", ratio=", f2, ",setRatio="), f3, "DarkerMixObserver-->", "SystemUi--Keyguard");
            }
            MultiUserContentHelper.Companion.setSystemFloatValue(context, DarkerMixObserver.KEY_DRAK_MIX_RATIO, f3, KeyguardUpdateMonitor.getCurrentUser());
        }
    }

    public DarkerMixObserver(Context context) {
        this.context = context;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Context getContext() {
        return this.context;
    }

    public final float getData() {
        return this.data;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return KEY_DRAK_MIX_RATIO;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        float defaultData;
        Context context = getContext();
        if (context != null) {
            defaultData = Companion.getDarkMixRatio(context);
        } else {
            KgdLogUtil.w(TAG, "onChange: Context is null!");
            defaultData = Companion.getDefaultData();
        }
        this.data = defaultData;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "DarkerMixObserver-->".concat("onChange: data=" + this.data + " userid=" + KeyguardUpdateMonitor.getCurrentUser()));
        }
        super.onChange(z);
    }
}
