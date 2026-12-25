package com.oplus.systemui.qs.detail.binder;

import android.widget.TextView;
import com.android.systemui.FontSizeUtils;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.util.QsFontUtil;
import com.oplus.systemui.qs.detail.viewmodel.QSDetailContainerViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSDetailContainerBinder$collectHintTextState$2 implements FlowCollector {
    public /* synthetic */ TextView $hintTextView;
    public /* synthetic */ QSDetailContainerViewModel $viewModel;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        boolean zHasHint = this.$viewModel.hasHint();
        TextView textView = this.$hintTextView;
        if (zHasHint) {
            textView.setVisibility(0);
            QsFontUtil.setTextFontVariation(this.$hintTextView);
            FontSizeUtils.updateFontSize(this.$hintTextView, R.dimen.qs_detail_hint_text_size);
        } else {
            textView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }
}
