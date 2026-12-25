package com.android.wm.shell.compatui.api;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.repository.GenericRepository;
import com.android.wm.shell.repository.MemoryRepositoryImpl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CompatUIRepository implements GenericRepository<String, CompatUISpec> {
    private final /* synthetic */ MemoryRepositoryImpl<String, CompatUISpec> $$delegate_0 = new MemoryRepositoryImpl<>(new CompatUIRepository$$ExternalSyntheticLambda0());

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __delegate_0$lambda$0(String str) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, "CompatUIRepository: %s", new Object[]{str});
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean delete(String str) {
        return this.$$delegate_0.delete(str);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public void dump() {
        this.$$delegate_0.dump();
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean executeOn(String str, boolean z, Function1 function1) {
        return this.$$delegate_0.executeOn(str, z, function1);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public CompatUISpec find(String str) {
        return this.$$delegate_0.find((MemoryRepositoryImpl<String, CompatUISpec>) str);
    }

    public final boolean registerSpec(CompatUISpec compatUISpec) {
        return insert(compatUISpec.getName(), compatUISpec, true);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean update(String str, Function1 function1) {
        return this.$$delegate_0.update(str, function1);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public List<CompatUISpec> find(Function2 function2) {
        return this.$$delegate_0.find(function2);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean insert(String str, Function0 function0, boolean z) {
        return this.$$delegate_0.insert((MemoryRepositoryImpl<String, CompatUISpec>) str, function0, z);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean insert(String str, CompatUISpec compatUISpec, boolean z) {
        return this.$$delegate_0.insert((MemoryRepositoryImpl<String, CompatUISpec>) str, (String) compatUISpec, z);
    }
}
