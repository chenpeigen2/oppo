package com.oplusos.systemui.common.receiver;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import com.android.systemui.common.settings.others.ThemeBundleUtils;
import com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl;
import com.oplus.theme.OplusThirdPartUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ThemeReceiver extends AbstractReceiver {
    public static final String MATERIAL_COLOR_MODE = "material_color_mode";
    private static final String TAG = "ThemeReceiver";
    private static final String THEME_APPLIED_FLAG = "theme_applied_flag";
    public static final String THEME_CHANGE_MODE = "theme_change_mode";
    public static final String THEME_SKIN_CHANGED = "theme_skin_changed";
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ThemeReceiver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.receiver.ThemeReceiver$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements IReceiverListener {
        public /* synthetic */ ThemeReceiver this$0;

        @Override // com.oplusos.systemui.common.receiver.IReceiverListener
        public final void onReceive(Context context, Intent intent) {
            ThemeReceiver.init(context);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.receiver.ThemeReceiver$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements IReceiverListener {
        @Override // com.oplusos.systemui.common.receiver.IReceiverListener
        public final void onReceive(Context context, Intent intent) throws Resources.NotFoundException {
            ThemeBundleUtils.Companion.init(context);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ThemeReceiver getInstance() {
            return (ThemeReceiver) ThemeReceiver.instance$delegate.getValue();
        }
    }

    public static void init(Context context) {
        try {
            int globalIntValue = MultiUserContentHelper.Companion.getGlobalIntValue(context, THEME_APPLIED_FLAG, 0);
            boolean defaultTheme = OplusThirdPartUtil.getDefaultTheme();
            boolean z = (globalIntValue & 256) == 256;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "ThemeReceiver-->".concat("getCurrentThemeBuildInOS isDefaultTheme:" + defaultTheme + " isBuildInTheme:" + z + " themeAppliedFlag:" + globalIntValue));
            }
        } catch (Throwable th) {
            Log.e(TAG, "getCurrentThemeBuildInOS Throwable:" + th);
        }
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public void afterRegister(Context context) {
        super.afterRegister(context);
        init(context);
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public void beforeRegister(IntentFilter intentFilter) {
        super.beforeRegister(intentFilter);
        intentFilter.setPriority(1000);
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{OplusKeyguardUpdateMonitorExImpl.ACTION_SKIN_CHANGED};
    }
}
