package com.android.systemui.unfold.data.repository;

import com.android.systemui.unfold.updates.DeviceFoldStateProvider;
import com.android.systemui.unfold.updates.FoldStateProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FoldStateRepositoryImpl$foldUpdate$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FoldStateRepositoryImpl f$0;
    public /* synthetic */ FoldStateProvider.FoldUpdatesListener f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                FoldStateRepositoryImpl foldStateRepositoryImpl = this.f$0;
                FoldStateRepositoryImpl$foldUpdate$1$callback$1 foldStateRepositoryImpl$foldUpdate$1$callback$1 = (FoldStateRepositoryImpl$foldUpdate$1$callback$1) this.f$1;
                DeviceFoldStateProvider deviceFoldStateProvider = (DeviceFoldStateProvider) foldStateRepositoryImpl.foldStateProvider;
                deviceFoldStateProvider.getClass();
                deviceFoldStateProvider.removeCallback((FoldStateProvider.FoldUpdatesListener) foldStateRepositoryImpl$foldUpdate$1$callback$1);
                break;
            default:
                FoldStateRepositoryImpl foldStateRepositoryImpl2 = this.f$0;
                FoldStateRepositoryImpl$hingeAngle$1$callback$1 foldStateRepositoryImpl$hingeAngle$1$callback$1 = (FoldStateRepositoryImpl$hingeAngle$1$callback$1) this.f$1;
                DeviceFoldStateProvider deviceFoldStateProvider2 = (DeviceFoldStateProvider) foldStateRepositoryImpl2.foldStateProvider;
                deviceFoldStateProvider2.getClass();
                deviceFoldStateProvider2.removeCallback((FoldStateProvider.FoldUpdatesListener) foldStateRepositoryImpl$hingeAngle$1$callback$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
