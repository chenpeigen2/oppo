package com.android.wm.shell.desktopai.core;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.desktopai.api.CujHandler;
import com.android.wm.shell.desktopai.api.CujHandlerId;
import com.android.wm.shell.desktopai.extensions.ace.ContextEngineCujHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.repository.GenericRepository;
import com.android.wm.shell.repository.MemoryRepositoryImpl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes7.dex */
public final class CujHandlerRegistry implements GenericRepository<CujHandlerId, CujHandler> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "CujHandlerRegistry";
    private final /* synthetic */ MemoryRepositoryImpl<CujHandlerId, CujHandler> $$delegate_0 = new MemoryRepositoryImpl<>(new CujHandlerRegistry$$ExternalSyntheticLambda0());

    public CujHandlerRegistry(ShellCujHandler shellCujHandler, ContextEngineCujHandler contextEngineCujHandler) {
        register(CujHandlerId.ShellCujHandler.INSTANCE, shellCujHandler);
        register(CujHandlerId.PersonalContextCujHandler.INSTANCE, contextEngineCujHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __delegate_0$lambda$0(String str) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_AI, "CujHandlerRegistry: CujHandlerRegistry: %s", new Object[]{str});
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean delete(CujHandlerId cujHandlerId) {
        return this.$$delegate_0.delete(cujHandlerId);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public void dump() {
        this.$$delegate_0.dump();
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean executeOn(CujHandlerId cujHandlerId, boolean z, Function1 function1) {
        return this.$$delegate_0.executeOn(cujHandlerId, z, function1);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public CujHandler find(CujHandlerId cujHandlerId) {
        return this.$$delegate_0.find((MemoryRepositoryImpl<CujHandlerId, CujHandler>) cujHandlerId);
    }

    public final CujHandler get(CujHandlerId cujHandlerId) {
        return find(cujHandlerId);
    }

    public final void register(CujHandlerId cujHandlerId, CujHandler cujHandler) {
        GenericRepository.insert$default((GenericRepository) this, (Object) cujHandlerId, (Object) cujHandler, false, 4, (Object) null);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean update(CujHandlerId cujHandlerId, Function1 function1) {
        return this.$$delegate_0.update(cujHandlerId, function1);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public List<CujHandler> find(Function2 function2) {
        return this.$$delegate_0.find(function2);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean insert(CujHandlerId cujHandlerId, Function0 function0, boolean z) {
        return this.$$delegate_0.insert((MemoryRepositoryImpl<CujHandlerId, CujHandler>) cujHandlerId, function0, z);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean insert(CujHandlerId cujHandlerId, CujHandler cujHandler, boolean z) {
        return this.$$delegate_0.insert((MemoryRepositoryImpl<CujHandlerId, CujHandler>) cujHandlerId, (CujHandlerId) cujHandler, z);
    }
}
