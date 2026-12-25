package com.oplus.systemui.qs.detail.viewmodel;

import com.android.systemui.plugins.qs.DetailAdapter;
import com.oplus.systemui.qs.detail.data.QSDetailRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QSDetailHeaderViewModel {
    private final DetailAdapter detailAdapter;
    private final QSDetailRepository detailRepository;
    private final Flow switchState;
    private final Flow titleTextColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        QSDetailHeaderViewModel create(DetailAdapter detailAdapter, QSDetailRepository qSDetailRepository);
    }

    public QSDetailHeaderViewModel(DetailAdapter detailAdapter, QSDetailRepository qSDetailRepository) {
        this.detailAdapter = detailAdapter;
        this.detailRepository = qSDetailRepository;
        Flow updateConfigEvent = qSDetailRepository.getUpdateConfigEvent();
        QSDetailHeaderViewModel$special$$inlined$map$1 qSDetailHeaderViewModel$special$$inlined$map$1 = new QSDetailHeaderViewModel$special$$inlined$map$1();
        qSDetailHeaderViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = updateConfigEvent;
        qSDetailHeaderViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.titleTextColor = FlowKt.distinctUntilChanged(qSDetailHeaderViewModel$special$$inlined$map$1);
        this.switchState = qSDetailRepository.getSwitchState();
    }

    public final Flow getSwitchState() {
        return this.switchState;
    }

    public final CharSequence getTitle() {
        return this.detailAdapter.getTitle();
    }

    public final Flow getTitleTextColor() {
        return this.titleTextColor;
    }

    public final void setToggleState(boolean z) {
        this.detailAdapter.setToggleState(z);
    }

    public final boolean turnOnSwitchWhenAttach() {
        return this.detailAdapter.turnOnSwitchWhenAttach();
    }
}
