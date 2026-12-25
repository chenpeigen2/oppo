package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession;

import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.List;
import java.util.Stack;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IAlgSession {
    IStepStatus first();

    List<Stack<IStepStatus>> getStackList();

    IStepStatus last();

    void push(IStepStatus iStepStatus);

    void startDrag(List<TileConfig> list, int i);
}
