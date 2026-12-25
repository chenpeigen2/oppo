package com.android.systemui.display.domain.interactor;

import com.android.app.displaylib.DisplayRepository;
import com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1;
import com.android.app.displaylib.ExternalDisplayConnectionType;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1 implements ConnectedDisplayInteractor.PendingDisplay {
    public /* synthetic */ DisplayRepository.PendingDisplay $this_toInteractorPendingDisplay;
    public ExternalDisplayConnectionType connectionType;
    public int id;

    @Override // com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor.PendingDisplay
    public final Object enable(Continuation continuation) {
        Object objEnable = ((DisplayRepositoryImpl$pendingDisplay$1$1) this.$this_toInteractorPendingDisplay).enable(continuation);
        return objEnable == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEnable : Unit.INSTANCE;
    }

    @Override // com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor.PendingDisplay
    public ExternalDisplayConnectionType getConnectionType() {
        return this.connectionType;
    }

    @Override // com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor.PendingDisplay
    public int getId() {
        return this.id;
    }

    @Override // com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor.PendingDisplay
    public final Object ignore(Continuation continuation) {
        Object objIgnore = ((DisplayRepositoryImpl$pendingDisplay$1$1) this.$this_toInteractorPendingDisplay).ignore(continuation);
        return objIgnore == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIgnore : Unit.INSTANCE;
    }

    @Override // com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor.PendingDisplay
    public final Object updateConnectionPreference(ExternalDisplayConnectionType externalDisplayConnectionType, Continuation continuation) {
        Object objUpdateConnectionPreference = ((DisplayRepositoryImpl$pendingDisplay$1$1) this.$this_toInteractorPendingDisplay).updateConnectionPreference(externalDisplayConnectionType, continuation);
        return objUpdateConnectionPreference == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateConnectionPreference : Unit.INSTANCE;
    }
}
