package com.android.systemui.qs.composefragment;

import com.android.systemui.plugins.qs.QS;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentCompose$setListenerCollections$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QSFragmentCompose f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ Ref$IntRef f$2;

    /* JADX WARN: Type inference failed for: r2v12, types: [T, java.lang.Boolean] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QSFragmentCompose qSFragmentCompose = this.f$0;
        Ref$ObjectRef ref$ObjectRef = this.f$1;
        Ref$IntRef ref$IntRef = this.f$2;
        QS.ScrollListener scrollListener = (QS.ScrollListener) qSFragmentCompose.scrollListener.getValue();
        if (scrollListener != null) {
            scrollListener.onQsPanelScrollChanged(qSFragmentCompose.scrollState.getValue());
        }
        T t = ref$ObjectRef.element;
        QSFragmentComposeViewModel qSFragmentComposeViewModel = qSFragmentCompose.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        if (!Intrinsics.areEqual(t, Boolean.valueOf(qSFragmentComposeViewModel.getQqsMediaVisible()))) {
            QSFragmentComposeViewModel qSFragmentComposeViewModel2 = qSFragmentCompose.viewModel;
            if (qSFragmentComposeViewModel2 == null) {
                qSFragmentComposeViewModel2 = null;
            }
            ref$ObjectRef.element = Boolean.valueOf(qSFragmentComposeViewModel2.getQqsMediaVisible());
            Consumer consumer = (Consumer) qSFragmentCompose.collapsedMediaVisibilityChangedListener.getValue();
            if (consumer != null) {
                QSFragmentComposeViewModel qSFragmentComposeViewModel3 = qSFragmentCompose.viewModel;
                if (qSFragmentComposeViewModel3 == null) {
                    qSFragmentComposeViewModel3 = null;
                }
                consumer.accept(Boolean.valueOf(qSFragmentComposeViewModel3.getQqsMediaVisible()));
            }
        }
        int i = ref$IntRef.element;
        QSFragmentComposeViewModel qSFragmentComposeViewModel4 = qSFragmentCompose.viewModel;
        if (qSFragmentComposeViewModel4 == null) {
            qSFragmentComposeViewModel4 = null;
        }
        if (i != qSFragmentComposeViewModel4.getQqsHeight()) {
            QSFragmentComposeViewModel qSFragmentComposeViewModel5 = qSFragmentCompose.viewModel;
            ref$IntRef.element = (qSFragmentComposeViewModel5 != null ? qSFragmentComposeViewModel5 : null).getQqsHeight();
            QS.QqsHeightListener qqsHeightListener = (QS.QqsHeightListener) qSFragmentCompose.qqsHeightListener.getValue();
            if (qqsHeightListener != null) {
                qqsHeightListener.onQqsHeightChanged();
            }
        }
        return Unit.INSTANCE;
    }
}
