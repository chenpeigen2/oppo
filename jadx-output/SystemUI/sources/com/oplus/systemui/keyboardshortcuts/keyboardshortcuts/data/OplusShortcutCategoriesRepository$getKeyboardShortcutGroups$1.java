package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusShortcutCategoriesRepository$getKeyboardShortcutGroups$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OplusShortcutCategoriesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusShortcutCategoriesRepository$getKeyboardShortcutGroups$1(OplusShortcutCategoriesRepository oplusShortcutCategoriesRepository, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = oplusShortcutCategoriesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return OplusShortcutCategoriesRepository.access$getKeyboardShortcutGroups(this.this$0, 0, this);
    }
}
