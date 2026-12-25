package com.android.wm.shell.compatui.api;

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
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class CompatUIComponentRepository implements GenericRepository<String, UIComponentItem> {
    private final /* synthetic */ MemoryRepositoryImpl<String, UIComponentItem> $$delegate_0 = new MemoryRepositoryImpl<>(new CompatUIComponentRepository$$ExternalSyntheticLambda0());

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __delegate_0$lambda$0(String str) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, "CompatUIComponentRepository: %s", new Object[]{str});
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
    public UIComponentItem find(String str) {
        return this.$$delegate_0.find((MemoryRepositoryImpl<String, UIComponentItem>) str);
    }

    public final void registerUIComponent(String str, CompatUIComponent compatUIComponent, CompatUIComponentState compatUIComponentState) {
        GenericRepository.insert$default((GenericRepository) this, (Object) str, (Object) new UIComponentItem(compatUIComponent, compatUIComponentState), false, 4, (Object) null);
    }

    public final <T extends CompatUIComponentState> T stateForComponent(String str) {
        UIComponentItem uIComponentItemFind = find(str);
        if (uIComponentItemFind != null) {
            uIComponentItemFind.getComponentState();
        }
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    public final void unregisterUIComponent(String str) {
        delete(str);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean update(String str, Function1 function1) {
        return this.$$delegate_0.update(str, function1);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public List<UIComponentItem> find(Function2 function2) {
        return this.$$delegate_0.find(function2);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean insert(String str, Function0 function0, boolean z) {
        return this.$$delegate_0.insert((MemoryRepositoryImpl<String, UIComponentItem>) str, function0, z);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean insert(String str, UIComponentItem uIComponentItem, boolean z) {
        return this.$$delegate_0.insert((MemoryRepositoryImpl<String, UIComponentItem>) str, (String) uIComponentItem, z);
    }
}
