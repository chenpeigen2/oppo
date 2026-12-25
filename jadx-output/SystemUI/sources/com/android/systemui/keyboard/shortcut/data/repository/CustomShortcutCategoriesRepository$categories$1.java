package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.pm.PackageManager;
import android.hardware.input.InputGestureData;
import android.view.InputDevice;
import com.android.systemui.keyboard.shortcut.data.model.InternalGroupsSource;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CustomShortcutCategoriesRepository$categories$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CustomShortcutCategoriesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomShortcutCategoriesRepository$categories$1(CustomShortcutCategoriesRepository customShortcutCategoriesRepository, Continuation continuation) {
        super(3, continuation);
        this.this$0 = customShortcutCategoriesRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CustomShortcutCategoriesRepository$categories$1 customShortcutCategoriesRepository$categories$1 = new CustomShortcutCategoriesRepository$categories$1(this.this$0, (Continuation) obj3);
        customShortcutCategoriesRepository$categories$1.L$0 = (InputDevice) obj;
        customShortcutCategoriesRepository$categories$1.L$1 = (List) obj2;
        return customShortcutCategoriesRepository$categories$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws PackageManager.NameNotFoundException {
        List<InternalGroupsSource> list;
        InputDevice inputDevice = (InputDevice) this.L$0;
        List<InputGestureData> list2 = (List) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (inputDevice == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            List<InternalGroupsSource> internalGroupSources = this.this$0.inputGestureDataAdapter.toInternalGroupSources(list2);
            ShortcutCategoriesUtils shortcutCategoriesUtils = this.this$0.shortcutCategoriesUtils;
            int id = inputDevice.getId();
            List<InternalGroupsSource> list3 = internalGroupSources;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((InternalGroupsSource) it.next()).getGroups());
            }
            this.L$0 = inputDevice;
            this.L$1 = SpillingKt.nullOutSpilledVariable(list2);
            this.L$2 = internalGroupSources;
            this.label = 1;
            Object objFetchSupportedKeyCodes = shortcutCategoriesUtils.fetchSupportedKeyCodes(id, arrayList, this);
            if (objFetchSupportedKeyCodes == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = internalGroupSources;
            obj = objFetchSupportedKeyCodes;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = (List) this.L$2;
            ResultKt.throwOnFailure(obj);
        }
        Set<Integer> set = (Set) obj;
        CustomShortcutCategoriesRepository customShortcutCategoriesRepository = this.this$0;
        ArrayList arrayList2 = new ArrayList();
        for (InternalGroupsSource internalGroupsSource : list) {
            ShortcutCategory shortcutCategoryFetchShortcutCategory = customShortcutCategoriesRepository.shortcutCategoriesUtils.fetchShortcutCategory(internalGroupsSource.getType(), internalGroupsSource.getGroups(), inputDevice, set);
            if (shortcutCategoryFetchShortcutCategory != null) {
                arrayList2.add(shortcutCategoryFetchShortcutCategory);
            }
        }
        return arrayList2;
    }
}
