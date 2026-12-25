package com.android.systemui.screencapture.ui;

import android.media.projection.IMediaProjection;
import android.media.projection.MediaProjectionConfig;
import android.os.UserHandle;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.screencapture.common.ScreenCaptureComponent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.ui.ShareScreenActivity;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShareScreenActivity$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShareScreenActivity f$0;
    public /* synthetic */ ScreenCaptureUiParameters.ShareScreen f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ ScreenCaptureComponent f$3;
    public /* synthetic */ IMediaProjection f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ UserHandle f$6;
    public /* synthetic */ String f$7;
    public /* synthetic */ MediaProjectionConfig f$8;

    public /* synthetic */ ShareScreenActivity$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ShareScreenActivity shareScreenActivity = this.f$0;
                ScreenCaptureUiParameters.ShareScreen shareScreen = this.f$1;
                int i = this.f$2;
                ScreenCaptureComponent screenCaptureComponent = this.f$3;
                IMediaProjection iMediaProjection = this.f$4;
                boolean z = this.f$5;
                UserHandle userHandle = this.f$6;
                String str = this.f$7;
                MediaProjectionConfig mediaProjectionConfig = this.f$8;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ShareScreenActivity.Companion companion = ShareScreenActivity.Companion;
                int i2 = 1;
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1767099053, iIntValue, -1, "com.android.systemui.screencapture.ui.ShareScreenActivity.onCreate.<anonymous> (ShareScreenActivity.kt:115)");
                    }
                    ShareScreenActivity$$ExternalSyntheticLambda0 shareScreenActivity$$ExternalSyntheticLambda0 = new ShareScreenActivity$$ExternalSyntheticLambda0(i2);
                    shareScreenActivity$$ExternalSyntheticLambda0.f$0 = shareScreenActivity;
                    shareScreenActivity$$ExternalSyntheticLambda0.f$1 = shareScreen;
                    shareScreenActivity$$ExternalSyntheticLambda0.f$2 = i;
                    shareScreenActivity$$ExternalSyntheticLambda0.f$3 = screenCaptureComponent;
                    shareScreenActivity$$ExternalSyntheticLambda0.f$4 = iMediaProjection;
                    shareScreenActivity$$ExternalSyntheticLambda0.f$5 = z;
                    shareScreenActivity$$ExternalSyntheticLambda0.f$6 = userHandle;
                    shareScreenActivity$$ExternalSyntheticLambda0.f$7 = str;
                    shareScreenActivity$$ExternalSyntheticLambda0.f$8 = mediaProjectionConfig;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-1802480055, true, shareScreenActivity$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                return ShareScreenActivity.m6626$r8$lambda$akeSmTK1zMoY_86T8rKuJZdA9k(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, (Composer) obj, ((Integer) obj2).intValue());
        }
    }
}
