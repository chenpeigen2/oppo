package com.android.systemui.accessibility.shortcutchooser.domain.interactor;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ShortcutChooserDialogInteractor$processShortcutChooserIntent$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShortcutChooserDialogInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutChooserDialogInteractor$processShortcutChooserIntent$1(ShortcutChooserDialogInteractor shortcutChooserDialogInteractor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = shortcutChooserDialogInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ShortcutChooserDialogInteractor.access$processShortcutChooserIntent(this.this$0, null, this);
    }
}
