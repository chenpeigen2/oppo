package com.android.systemui.qs.composefragment;

import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSFragmentCompose f$0;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        boolean z = false;
        QSFragmentCompose qSFragmentCompose = this.f$0;
        switch (i) {
            case 0:
                QSFragmentComposeViewModel qSFragmentComposeViewModel = qSFragmentCompose.viewModel;
                return Float.valueOf((qSFragmentComposeViewModel != null ? qSFragmentComposeViewModel : null).getExpansionState().getProgress());
            case 1:
                QSFragmentComposeViewModel qSFragmentComposeViewModel2 = qSFragmentCompose.viewModel;
                if (qSFragmentComposeViewModel2 == null) {
                    qSFragmentComposeViewModel2 = null;
                }
                if (qSFragmentComposeViewModel2.isQsVisibleAndAnyShadeExpanded()) {
                    QSFragmentComposeViewModel qSFragmentComposeViewModel3 = qSFragmentCompose.viewModel;
                    if (qSFragmentComposeViewModel3 == null) {
                        qSFragmentComposeViewModel3 = null;
                    }
                    if (qSFragmentComposeViewModel3.getExpansionState().getProgress() > 2.0E-6f) {
                        QSFragmentComposeViewModel qSFragmentComposeViewModel4 = qSFragmentCompose.viewModel;
                        if (qSFragmentComposeViewModel4 == null) {
                            qSFragmentComposeViewModel4 = null;
                        }
                        if (!qSFragmentComposeViewModel4.isEditing()) {
                            QSFragmentComposeViewModel qSFragmentComposeViewModel5 = qSFragmentCompose.viewModel;
                            if (!(qSFragmentComposeViewModel5 != null ? qSFragmentComposeViewModel5 : null).isStackScrollerOverscrolling()) {
                                z = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                QSFragmentComposeViewModel qSFragmentComposeViewModel6 = qSFragmentCompose.viewModel;
                return Float.valueOf((qSFragmentComposeViewModel6 != null ? qSFragmentComposeViewModel6 : null).getExpansionState().getProgress());
            case 3:
                QSFragmentComposeViewModel qSFragmentComposeViewModel7 = qSFragmentCompose.viewModel;
                if (qSFragmentComposeViewModel7 == null) {
                    qSFragmentComposeViewModel7 = null;
                }
                if (qSFragmentComposeViewModel7.isQsVisibleAndAnyShadeExpanded()) {
                    QSFragmentComposeViewModel qSFragmentComposeViewModel8 = qSFragmentCompose.viewModel;
                    if (qSFragmentComposeViewModel8 == null) {
                        qSFragmentComposeViewModel8 = null;
                    }
                    if (qSFragmentComposeViewModel8.getExpansionState().getProgress() < 1.0f) {
                        QSFragmentComposeViewModel qSFragmentComposeViewModel9 = qSFragmentCompose.viewModel;
                        if (!(qSFragmentComposeViewModel9 != null ? qSFragmentComposeViewModel9 : null).isEditing()) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 4:
                QSFragmentComposeViewModel qSFragmentComposeViewModel10 = qSFragmentCompose.viewModel;
                return (qSFragmentComposeViewModel10 != null ? qSFragmentComposeViewModel10 : null).getExpansionState();
            case 5:
                QSFragmentComposeViewModel qSFragmentComposeViewModel11 = qSFragmentCompose.viewModel;
                return Boolean.valueOf((qSFragmentComposeViewModel11 != null ? qSFragmentComposeViewModel11 : null).isQsVisibleAndAnyShadeExpanded());
            case 6:
                QSFragmentComposeViewModel qSFragmentComposeViewModel12 = qSFragmentCompose.viewModel;
                return Boolean.valueOf((qSFragmentComposeViewModel12 != null ? qSFragmentComposeViewModel12 : null).isQsFullyExpanded());
            default:
                QSFragmentComposeViewModel qSFragmentComposeViewModel13 = qSFragmentCompose.viewModel;
                return Boolean.valueOf((qSFragmentComposeViewModel13 != null ? qSFragmentComposeViewModel13 : null).isQsFullyCollapsed());
        }
    }
}
