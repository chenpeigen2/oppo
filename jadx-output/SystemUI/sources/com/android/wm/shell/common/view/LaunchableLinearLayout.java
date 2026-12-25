package com.android.wm.shell.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class LaunchableLinearLayout extends LinearLayout implements LaunchableView {
    private final LaunchableViewDelegate delegate;

    public LaunchableLinearLayout(Context context) {
        super(context);
        LaunchableLinearLayout$$ExternalSyntheticLambda0 launchableLinearLayout$$ExternalSyntheticLambda0 = new LaunchableLinearLayout$$ExternalSyntheticLambda0();
        launchableLinearLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableLinearLayout$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delegate$lambda$0(LaunchableLinearLayout launchableLinearLayout, int i) {
        super.setVisibility(i);
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.common.view.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        this.delegate.setShouldBlockVisibilityChanges(z);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.delegate.setVisibility(i);
    }

    public LaunchableLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LaunchableLinearLayout$$ExternalSyntheticLambda0 launchableLinearLayout$$ExternalSyntheticLambda0 = new LaunchableLinearLayout$$ExternalSyntheticLambda0();
        launchableLinearLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableLinearLayout$$ExternalSyntheticLambda0);
    }

    public LaunchableLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LaunchableLinearLayout$$ExternalSyntheticLambda0 launchableLinearLayout$$ExternalSyntheticLambda0 = new LaunchableLinearLayout$$ExternalSyntheticLambda0();
        launchableLinearLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableLinearLayout$$ExternalSyntheticLambda0);
    }

    public LaunchableLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        LaunchableLinearLayout$$ExternalSyntheticLambda0 launchableLinearLayout$$ExternalSyntheticLambda0 = new LaunchableLinearLayout$$ExternalSyntheticLambda0();
        launchableLinearLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableLinearLayout$$ExternalSyntheticLambda0);
    }
}
