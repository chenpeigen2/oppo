package com.android.systemui.keyboard.shortcut.ui.viewmodel;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ShortcutHelperViewModel$getDefaultSelectedCategory$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShortcutHelperViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutHelperViewModel$getDefaultSelectedCategory$1(ShortcutHelperViewModel shortcutHelperViewModel, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = shortcutHelperViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ShortcutHelperViewModel.access$getDefaultSelectedCategory(this.this$0, null, this);
    }
}
