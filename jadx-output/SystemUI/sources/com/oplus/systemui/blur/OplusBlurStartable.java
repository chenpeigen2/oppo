package com.oplus.systemui.blur;

import android.content.Context;
import android.os.Handler;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SystemSettings;
import com.android.systemui.util.settings.UserSettingsProxy;
import com.oplus.posteffect.Blur;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBlurStartable implements CoreStartable {
    private static final String BLUR_SETTING_KEY = "system_material_blur_enable";
    public static final Companion Companion = new Companion();
    private static final String FLUID_GLASS_SWITCH_SETTING_KEY = "qs_settings_fluid_glass_switch";
    private static final String STROKE_SETTING_KEY = "system_material_stroke_enable";
    private static final String TAG = "OplusBlurStartable";
    private final Context context;
    private final Handler handler;
    private final SecureSettings secureSettings;
    private final SystemSettings systemSettings;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.blur.OplusBlurStartable$start$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusBlurStartable this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OplusBlurStartable.access$publishMaterialSettings(this.this$0);
                    break;
                default:
                    LogUtil.i$default(LogUtil.TAG_COMMON, OplusBlurStartable.TAG, "initBlur", null, 8);
                    Blur.initBlur(this.this$0.context);
                    break;
            }
        }
    }

    public OplusBlurStartable(Handler handler, Context context, UserTracker userTracker, SystemSettings systemSettings, SecureSettings secureSettings) {
        this.handler = handler;
        this.context = context;
        this.userTracker = userTracker;
        this.systemSettings = systemSettings;
        this.secureSettings = secureSettings;
    }

    public static final void access$publishMaterialSettings(OplusBlurStartable oplusBlurStartable) {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet() && ScrimUtil.isLowGaussianLevel(oplusBlurStartable.context, false)) {
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "is Tablet and is LowGaussianLevel, not publish", null, 8);
            return;
        }
        int userId = oplusBlurStartable.userTracker.getUserId();
        boolean zIsOs16BgDefaultOn = GaussBlurUtils.isOs16BgDefaultOn();
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(zIsOs16BgDefaultOn ? 1 : 0, "[getFluidGlassValue] defaultValue: "), null, 8);
        int intForUser = oplusBlurStartable.secureSettings.getIntForUser(FLUID_GLASS_SWITCH_SETTING_KEY, zIsOs16BgDefaultOn ? 1 : 0, userId);
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(intForUser, "fluidGlassValue: "), null, 8);
        if (intForUser == 0) {
            return;
        }
        if (!ScrimUtil.isLowGaussianLevel(oplusBlurStartable.context, false)) {
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "is not LowGaussianLevel, set BLUR_SETTING_KEY to 1", null, 8);
            putIfChanged(oplusBlurStartable.systemSettings, BLUR_SETTING_KEY, 1, userId);
        }
        putIfChanged(oplusBlurStartable.systemSettings, "system_material_stroke_enable", 1, userId);
        putIfChanged(oplusBlurStartable.secureSettings, FLUID_GLASS_SWITCH_SETTING_KEY, 0, userId);
    }

    public static void putIfChanged(UserSettingsProxy userSettingsProxy, String str, int i, int i2) {
        Object objM10817constructorimpl;
        String stringForUser;
        try {
            stringForUser = userSettingsProxy.getStringForUser(str, i2);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (Intrinsics.areEqual(stringForUser, String.valueOf(i))) {
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "curr: " + stringForUser + ", new: " + i + ", not change", null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "set " + str + "=" + i + " userId=" + i2 + " result=" + userSettingsProxy.putIntForUser(str, i, i2) + " previous=" + stringForUser, null, 8);
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            String message = thM10818exceptionOrNullimpl.getMessage();
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i2, "set ", str, " failed userId=", IssueRecordingState.TAG_TITLE_DELIMITER);
            sbM4621m.append(message);
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, sbM4621m.toString(), null, 8);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Handler handler = this.handler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
        NotificationFeatureOption.INSTANCE.getClass();
        boolean z = NotificationFeatureOption.isGaussBlurDisabled;
        boolean zIsLowGaussianLevel = ScrimUtil.isLowGaussianLevel(this.context, false);
        boolean zIsLightOsGaussianLevel = ScrimUtil.isLightOsGaussianLevel();
        if (z || (zIsLowGaussianLevel && !zIsLightOsGaussianLevel)) {
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("isGaussBlurDisabled: ", ", isLowGaussianLevel: ", z, zIsLowGaussianLevel), null, 8);
            return;
        }
        Handler handler2 = this.handler;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        handler2.post(anonymousClass12);
    }
}
