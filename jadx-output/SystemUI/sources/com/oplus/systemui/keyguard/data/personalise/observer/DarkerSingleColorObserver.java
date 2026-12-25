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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DarkerSingleColorObserver extends AbstractObserver {
    private static final String KEY_DARK_SINGLE_COLOR_RATIO = "key_keyguard_dark_single_color_ratio";
    private static final String TAG = "DarkerSingleColorObserver";
    public float data = 0.1f;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new DarkerSingleColorObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final float getDefaultData() {
            return AodFeatureOption.INSTANCE.getSFirstApiLevel() < 36 ? 0.2f : 0.1f;
        }

        public final float getDarkSingleColorRatio(Context context) {
            return MultiUserContentHelper.Companion.getSystemFloatValue(context, DarkerSingleColorObserver.KEY_DARK_SINGLE_COLOR_RATIO, getDefaultData(), KeyguardUpdateMonitor.getCurrentUser());
        }

        public final DarkerSingleColorObserver getInstance() {
            return (DarkerSingleColorObserver) DarkerSingleColorObserver.instance$delegate.getValue();
        }

        public final void saveDarkSingleColorRatio(Context context, float f, float f2) {
            float f3 = AodFeatureOption.INSTANCE.getSFirstApiLevel() < 36 ? f : f2;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("saveDarkSingleColorRatio: oldRatio=", f, ",ratio=", f2, ",setRatio="), f3, "DarkerSingleColorObserver-->", "SystemUi--Keyguard");
            }
            MultiUserContentHelper.Companion.setSystemFloatValue(context, DarkerSingleColorObserver.KEY_DARK_SINGLE_COLOR_RATIO, f3, KeyguardUpdateMonitor.getCurrentUser());
        }
    }

    public final float getData() {
        return this.data;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return KEY_DARK_SINGLE_COLOR_RATIO;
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
            defaultData = Companion.getDarkSingleColorRatio(context);
        } else {
            KgdLogUtil.w(TAG, "onChange: Context is null!");
            defaultData = Companion.getDefaultData();
        }
        this.data = defaultData;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "DarkerSingleColorObserver-->".concat("onChange: data=" + this.data + ",userid=" + KeyguardUpdateMonitor.getCurrentUser()));
        }
        super.onChange(z);
    }
}
