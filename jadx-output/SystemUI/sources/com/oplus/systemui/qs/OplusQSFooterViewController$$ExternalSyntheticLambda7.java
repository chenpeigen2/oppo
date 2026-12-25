package com.oplus.systemui.qs;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.util.ViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSFooterViewController$$ExternalSyntheticLambda7 implements ViewController.OnConfigurationChangedListener {
    public /* synthetic */ OplusQSFooterViewController f$0;

    @Override // com.android.systemui.util.ViewController.OnConfigurationChangedListener
    public final void onConfigurationChange(Configuration configuration) {
        OplusQSFooterViewController oplusQSFooterViewController = this.f$0;
        Resources resources = ((OplusQSFooterImpl) oplusQSFooterViewController.mView).getResources();
        oplusQSFooterViewController.mCollapseHeight = resources.getDimensionPixelSize(R.dimen.qs_footer_collapse_height);
        oplusQSFooterViewController.mExpandHeight = resources.getDimensionPixelSize(R.dimen.qs_footer_expand_height);
        oplusQSFooterViewController.mGapTop = resources.getDimensionPixelSize(R.dimen.qs_footer_gap_top);
    }
}
