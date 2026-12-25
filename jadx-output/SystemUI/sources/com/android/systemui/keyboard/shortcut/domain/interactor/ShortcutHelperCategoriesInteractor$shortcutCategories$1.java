package com.android.systemui.keyboard.shortcut.domain.interactor;

import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ShortcutHelperCategoriesInteractor$shortcutCategories$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ShortcutHelperCategoriesInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutHelperCategoriesInteractor$shortcutCategories$1(ShortcutHelperCategoriesInteractor shortcutHelperCategoriesInteractor, Continuation continuation) {
        super(5, continuation);
        this.this$0 = shortcutHelperCategoriesInteractor;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        ShortcutHelperCategoriesInteractor$shortcutCategories$1 shortcutHelperCategoriesInteractor$shortcutCategories$1 = new ShortcutHelperCategoriesInteractor$shortcutCategories$1(this.this$0, (Continuation) obj5);
        shortcutHelperCategoriesInteractor$shortcutCategories$1.L$0 = (List) obj;
        shortcutHelperCategoriesInteractor$shortcutCategories$1.L$1 = (List) obj2;
        shortcutHelperCategoriesInteractor$shortcutCategories$1.L$2 = (List) obj3;
        shortcutHelperCategoriesInteractor$shortcutCategories$1.Z$0 = zBooleanValue;
        return shortcutHelperCategoriesInteractor$shortcutCategories$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        List list2 = (List) this.L$1;
        List listEmptyList = (List) this.L$2;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ShortcutHelperCategoriesInteractor shortcutHelperCategoriesInteractor = this.this$0;
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) list2);
        if (!z) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return ShortcutHelperCategoriesInteractor.access$groupCategories(shortcutHelperCategoriesInteractor, CollectionsKt___CollectionsKt.plus((Collection) listPlus, (Iterable) listEmptyList));
    }
}
