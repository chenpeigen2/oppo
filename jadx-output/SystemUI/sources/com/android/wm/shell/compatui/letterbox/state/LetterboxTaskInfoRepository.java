package com.android.wm.shell.compatui.letterbox.state;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.repository.GenericRepository;
import com.android.wm.shell.repository.MemoryRepositoryImpl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public final class LetterboxTaskInfoRepository implements GenericRepository<Integer, LetterboxTaskInfoState> {
    private final /* synthetic */ MemoryRepositoryImpl<Integer, LetterboxTaskInfoState> $$delegate_0 = new MemoryRepositoryImpl<>(new LetterboxTaskInfoRepository$$ExternalSyntheticLambda0());

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __delegate_0$lambda$0(String str) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, "TaskInfoMemoryRepository: %s", new Object[]{str});
        return Unit.INSTANCE;
    }

    public boolean delete(int i) {
        return this.$$delegate_0.delete(Integer.valueOf(i));
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public void dump() {
        this.$$delegate_0.dump();
    }

    public boolean executeOn(int i, boolean z, Function1 function1) {
        return this.$$delegate_0.executeOn(Integer.valueOf(i), z, function1);
    }

    public LetterboxTaskInfoState find(int i) {
        return this.$$delegate_0.find((MemoryRepositoryImpl<Integer, LetterboxTaskInfoState>) Integer.valueOf(i));
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public /* bridge */ /* synthetic */ boolean insert(Integer num, LetterboxTaskInfoState letterboxTaskInfoState, boolean z) {
        return insert(num.intValue(), letterboxTaskInfoState, z);
    }

    public boolean update(int i, Function1 function1) {
        return this.$$delegate_0.update(Integer.valueOf(i), function1);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public /* bridge */ /* synthetic */ boolean delete(Integer num) {
        return delete(num.intValue());
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public /* bridge */ /* synthetic */ boolean executeOn(Integer num, boolean z, Function1 function1) {
        return executeOn(num.intValue(), z, function1);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public /* bridge */ /* synthetic */ boolean update(Integer num, Function1 function1) {
        return update(num.intValue(), function1);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public List<LetterboxTaskInfoState> find(Function2 function2) {
        return this.$$delegate_0.find(function2);
    }

    public boolean insert(int i, Function0 function0, boolean z) {
        return this.$$delegate_0.insert((MemoryRepositoryImpl<Integer, LetterboxTaskInfoState>) Integer.valueOf(i), function0, z);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public /* bridge */ /* synthetic */ LetterboxTaskInfoState find(Integer num) {
        return find(num.intValue());
    }

    public boolean insert(int i, LetterboxTaskInfoState letterboxTaskInfoState, boolean z) {
        return this.$$delegate_0.insert((MemoryRepositoryImpl<Integer, LetterboxTaskInfoState>) Integer.valueOf(i), (Integer) letterboxTaskInfoState, z);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public /* bridge */ /* synthetic */ boolean insert(Integer num, Function0 function0, boolean z) {
        return insert(num.intValue(), function0, z);
    }
}
