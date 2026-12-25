package com.oplus.systemui.qs.detail.viewmodel;

import android.content.Intent;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.qs.detail.data.QSDetailRepository;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSDetailFooterViewModel {
    private final DetailAdapter detailAdapter;
    private final QSDetailRepository detailRepository;
    private final String logTag;
    private final OplusQSActivityStarter oplusQSActivityStarter;
    private final SysUIViewDialogInteractor viewDialogInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        QSDetailFooterViewModel create(DetailAdapter detailAdapter, QSDetailRepository qSDetailRepository);
    }

    public QSDetailFooterViewModel(DetailAdapter detailAdapter, QSDetailRepository qSDetailRepository, SysUIViewDialogInteractor sysUIViewDialogInteractor, OplusQSActivityStarter oplusQSActivityStarter) {
        this.detailAdapter = detailAdapter;
        this.detailRepository = qSDetailRepository;
        this.viewDialogInteractor = sysUIViewDialogInteractor;
        this.oplusQSActivityStarter = oplusQSActivityStarter;
        this.logTag = FileProvider$$ExternalSyntheticOutline0.m("QSDetailFooterViewModel_", detailAdapter.getTag());
    }

    public final void onSettingsBtnClick(View view) {
        Intent settingsIntent = this.detailAdapter.getSettingsIntent();
        LogUtil.i$default(LogUtil.TAG_QS, this.logTag, "settingsBtnClickListener: onClick settingsIntent：=" + settingsIntent, null, 8);
        this.oplusQSActivityStarter.onAnimationButtonClicked(view, settingsIntent, OplusQSActivityStarter.QSTransitionAnimator.DIALOG);
    }

    public final void setDetailSettingsButton(TextView textView) {
        this.detailAdapter.setDetailSettingsButton(textView);
    }
}
