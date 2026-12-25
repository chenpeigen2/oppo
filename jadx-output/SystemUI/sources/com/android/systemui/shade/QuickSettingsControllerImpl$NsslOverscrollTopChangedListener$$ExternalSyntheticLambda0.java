package com.android.systemui.shade;

import com.android.systemui.shade.QuickSettingsControllerImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$NsslOverscrollTopChangedListener$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QuickSettingsControllerImpl.NsslOverscrollTopChangedListener f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QuickSettingsControllerImpl.NsslOverscrollTopChangedListener nsslOverscrollTopChangedListener = this.f$0;
        float f = this.f$1;
        nsslOverscrollTopChangedListener.getClass();
        StringBuilder sb = new StringBuilder("onOverscrollTopChanged: amount = ");
        sb.append(f);
        sb.append(", mExpansionEnabledPolicy = ");
        QuickSettingsControllerImpl quickSettingsControllerImpl = nsslOverscrollTopChangedListener.this$0;
        sb.append(quickSettingsControllerImpl.mExpansionEnabledPolicy);
        sb.append(", mExpansionEnabledAmbient = ");
        sb.append(quickSettingsControllerImpl.mExpansionEnabledAmbient);
        sb.append(",isQsEnabled=");
        ShadeInteractor shadeInteractor = quickSettingsControllerImpl.mShadeInteractor;
        sb.append(shadeInteractor.isQsEnabled().getValue());
        sb.append(",isShadeEnabled=");
        sb.append(shadeInteractor.isShadeEnabled().getValue());
        return sb.toString();
    }
}
