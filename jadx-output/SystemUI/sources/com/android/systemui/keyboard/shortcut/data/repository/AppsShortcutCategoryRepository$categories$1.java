package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.Context;
import android.content.pm.LauncherActivityInfo;
import com.android.systemui.R;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutIcon;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class AppsShortcutCategoryRepository$categories$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Context $context;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ AppsShortcutCategoryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppsShortcutCategoryRepository$categories$1(Context context, AppsShortcutCategoryRepository appsShortcutCategoryRepository, Continuation continuation) {
        super(3, continuation);
        this.$context = context;
        this.this$0 = appsShortcutCategoryRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AppsShortcutCategoryRepository$categories$1 appsShortcutCategoryRepository$categories$1 = new AppsShortcutCategoryRepository$categories$1(this.$context, this.this$0, (Continuation) obj3);
        appsShortcutCategoryRepository$categories$1.L$0 = (ShortcutHelperState) obj;
        appsShortcutCategoryRepository$categories$1.L$1 = (List) obj2;
        return appsShortcutCategoryRepository$categories$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ShortcutHelperState shortcutHelperState = (ShortcutHelperState) this.L$0;
        List list = (List) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if ((shortcutHelperState instanceof ShortcutHelperState.Inactive) || list.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ShortcutCategoryType.AppCategories appCategories = ShortcutCategoryType.AppCategories.INSTANCE;
        String string = this.$context.getString(R.string.keyboard_shortcut_group_applications);
        this.this$0.getClass();
        List<LauncherActivityInfo> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (LauncherActivityInfo launcherActivityInfo : list2) {
            arrayList.add(new Shortcut(launcherActivityInfo.getLabel().toString(), CollectionsKt__CollectionsKt.emptyList(), new ShortcutIcon(launcherActivityInfo.getApplicationInfo().packageName, launcherActivityInfo.getApplicationInfo().iconRes), false, launcherActivityInfo.getComponentName().getPackageName(), launcherActivityInfo.getComponentName().getClassName(), 24));
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new ShortcutCategory(appCategories, new ShortcutSubCategory(string, arrayList)));
    }
}
