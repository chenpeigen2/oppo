package com.android.systemui.shade.transition;

import android.content.Context;
import android.content.res.Configuration;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LargeScreenShadeInterpolatorImpl implements LargeScreenShadeInterpolator {
    private final CoroutineScope backgroundScope;
    private final Context context;
    public boolean inSplitShade;
    private final LargeScreenPortraitShadeInterpolator portraitShadeInterpolator;
    private final SplitShadeInterpolator splitShadeInterpolator;
    private final SplitShadeStateController splitShadeStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.transition.LargeScreenShadeInterpolatorImpl$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ LargeScreenShadeInterpolatorImpl this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.updateResources();
        }
    }

    public LargeScreenShadeInterpolatorImpl(ConfigurationController configurationController, Context context, SplitShadeInterpolator splitShadeInterpolator, LargeScreenPortraitShadeInterpolator largeScreenPortraitShadeInterpolator, SplitShadeStateController splitShadeStateController, ShadeModeInteractor shadeModeInteractor, CoroutineScope coroutineScope) {
        this.context = context;
        this.splitShadeInterpolator = splitShadeInterpolator;
        this.portraitShadeInterpolator = largeScreenPortraitShadeInterpolator;
        this.splitShadeStateController = splitShadeStateController;
        this.backgroundScope = coroutineScope;
        this.inSplitShade = shadeModeInteractor.isSplitShade();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass2);
        updateResources();
    }

    private final LargeScreenShadeInterpolator getImpl() {
        return this.inSplitShade ? this.splitShadeInterpolator : this.portraitShadeInterpolator;
    }

    @Override // com.android.systemui.shade.transition.LargeScreenShadeInterpolator
    public final float getBehindScrimAlpha(float f) {
        return getImpl().getBehindScrimAlpha(f);
    }

    public final boolean getInSplitShade$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.inSplitShade;
    }

    @Override // com.android.systemui.shade.transition.LargeScreenShadeInterpolator
    public final float getNotificationContentAlpha(float f) {
        return getImpl().getNotificationContentAlpha(f);
    }

    @Override // com.android.systemui.shade.transition.LargeScreenShadeInterpolator
    public final float getNotificationFooterAlpha(float f) {
        return getImpl().getNotificationFooterAlpha(f);
    }

    @Override // com.android.systemui.shade.transition.LargeScreenShadeInterpolator
    public final float getNotificationScrimAlpha(float f) {
        return getImpl().getNotificationScrimAlpha(f);
    }

    @Override // com.android.systemui.shade.transition.LargeScreenShadeInterpolator
    public final float getQsAlpha(float f) {
        return getImpl().getQsAlpha(f);
    }

    public final void setInSplitShade$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(boolean z) {
        this.inSplitShade = z;
    }

    public final void updateResources() {
        this.inSplitShade = this.splitShadeStateController.shouldUseSplitNotificationShade(this.context.getResources());
    }
}
