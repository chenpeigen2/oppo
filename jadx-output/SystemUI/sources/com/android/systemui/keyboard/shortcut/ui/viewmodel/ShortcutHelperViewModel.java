package com.android.systemui.keyboard.shortcut.ui.viewmodel;

import android.app.role.RoleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AccessibilityNewKt;
import androidx.compose.material.icons.filled.AndroidKt;
import androidx.compose.material.icons.filled.AppsKt;
import androidx.compose.material.icons.filled.KeyboardKt;
import androidx.compose.material.icons.filled.TvKt;
import androidx.compose.material.icons.filled.VerticalSplitKt;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.compose.ui.graphics.painter.DrawablePainter;
import com.android.systemui.R;
import com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutHelperCategoriesInteractor;
import com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutHelperCustomizationModeInteractor;
import com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutHelperStateInteractor;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.ui.model.IconSource;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import com.android.systemui.settings.UserTracker;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShortcutHelperViewModel {
    public static final Companion Companion = new Companion();
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context context;
    private final ShortcutHelperCustomizationModeInteractor customizationModeInteractor;
    public final int displayId;
    private final CoroutineScope displayScope;
    private final RoleManager roleManager;
    private final MutableStateFlow searchQuery;
    private final StateFlow shortcutsUiState;
    private final Flow shouldShow;
    private final ShortcutHelperStateInteractor stateInteractor;
    private final Context userContext;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ShortcutHelperViewModel(Context context, RoleManager roleManager, UserTracker userTracker, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, ShortcutHelperStateInteractor shortcutHelperStateInteractor, ShortcutHelperCategoriesInteractor shortcutHelperCategoriesInteractor, ShortcutHelperCustomizationModeInteractor shortcutHelperCustomizationModeInteractor, int i) {
        this.context = context;
        this.roleManager = roleManager;
        this.userTracker = userTracker;
        this.displayScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.stateInteractor = shortcutHelperStateInteractor;
        this.customizationModeInteractor = shortcutHelperCustomizationModeInteractor;
        this.displayId = i;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow("");
        this.searchQuery = MutableStateFlow;
        this.userContext = userTracker.createCurrentUserContext(userTracker.getUserContext());
        this.shouldShow = FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.combine(shortcutHelperCategoriesInteractor.getShortcutCategories(), shortcutHelperStateInteractor.getState(), new ShortcutHelperViewModel$shouldShow$1(this, null))), coroutineDispatcher);
        this.shortcutsUiState = FlowKt.stateIn(FlowKt.combine(MutableStateFlow, shortcutHelperCategoriesInteractor.getShortcutCategories(), shortcutHelperCustomizationModeInteractor.isCustomizationModeEnabled(), new ShortcutHelperViewModel$shortcutsUiState$1(this, null)), coroutineScope, SharingStarted.Companion.getLazily(), ShortcutsUiState.Inactive.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List access$convertCategoriesModelToUiModel(ShortcutHelperViewModel shortcutHelperViewModel, List list) {
        String string;
        IconSource iconSource;
        shortcutHelperViewModel.getClass();
        List<ShortcutCategory> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (ShortcutCategory shortcutCategory : list2) {
            ShortcutCategoryType type = shortcutCategory.getType();
            DrawablePainter drawablePainter = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            if (Intrinsics.areEqual(type, ShortcutCategoryType.System.INSTANCE)) {
                string = shortcutHelperViewModel.context.getString(R.string.shortcut_helper_category_system);
            } else if (Intrinsics.areEqual(type, ShortcutCategoryType.MultiTasking.INSTANCE)) {
                string = shortcutHelperViewModel.context.getString(R.string.shortcut_helper_category_multitasking);
            } else if (Intrinsics.areEqual(type, ShortcutCategoryType.InputMethodEditor.INSTANCE)) {
                string = shortcutHelperViewModel.context.getString(R.string.shortcut_helper_category_input);
            } else if (Intrinsics.areEqual(type, ShortcutCategoryType.AppCategories.INSTANCE)) {
                string = shortcutHelperViewModel.context.getString(R.string.shortcut_helper_category_app_shortcuts);
            } else if (type instanceof ShortcutCategoryType.CurrentApp) {
                ShortcutCategoryType.CurrentApp currentApp = (ShortcutCategoryType.CurrentApp) type;
                try {
                    PackageManager packageManager = shortcutHelperViewModel.userContext.getPackageManager();
                    string = packageManager.getApplicationLabel(packageManager.getApplicationInfo(currentApp.getPackageName(), 0)).toString();
                } catch (PackageManager.NameNotFoundException unused) {
                    MotionLayout$$ExternalSyntheticOutline0.m("Package Not found when retrieving Label for ", currentApp.getPackageName(), "ShortcutHelperViewModel");
                    string = "Current App";
                }
            } else {
                if (!Intrinsics.areEqual(type, ShortcutCategoryType.Accessibility.INSTANCE)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                string = shortcutHelperViewModel.context.getString(R.string.shortcutHelper_category_accessibility);
            }
            ShortcutCategoryType type2 = shortcutCategory.getType();
            int i = 2;
            if (Intrinsics.areEqual(type2, ShortcutCategoryType.System.INSTANCE)) {
                iconSource = new IconSource(TvKt.getTv(Icons.INSTANCE.getDefault()), drawablePainter, i);
            } else if (Intrinsics.areEqual(type2, ShortcutCategoryType.MultiTasking.INSTANCE)) {
                iconSource = new IconSource(VerticalSplitKt.getVerticalSplit(Icons.INSTANCE.getDefault()), objArr6 == true ? 1 : 0, i);
            } else if (Intrinsics.areEqual(type2, ShortcutCategoryType.InputMethodEditor.INSTANCE)) {
                iconSource = new IconSource(KeyboardKt.getKeyboard(Icons.INSTANCE.getDefault()), objArr5 == true ? 1 : 0, i);
            } else if (Intrinsics.areEqual(type2, ShortcutCategoryType.AppCategories.INSTANCE)) {
                iconSource = new IconSource(AppsKt.getApps(Icons.INSTANCE.getDefault()), objArr4 == true ? 1 : 0, i);
            } else if (type2 instanceof ShortcutCategoryType.CurrentApp) {
                try {
                    iconSource = new IconSource(objArr2 == true ? 1 : 0, new DrawablePainter(shortcutHelperViewModel.userContext.getPackageManager().getApplicationIcon(((ShortcutCategoryType.CurrentApp) type2).getPackageName())), 1);
                } catch (PackageManager.NameNotFoundException unused2) {
                    Log.w("ShortcutHelperViewModel", "Package not found when retrieving icon for " + ((ShortcutCategoryType.CurrentApp) type2).getPackageName());
                    iconSource = new IconSource(AndroidKt.getAndroid(Icons.INSTANCE.getDefault()), objArr == true ? 1 : 0, i);
                }
            } else {
                if (!Intrinsics.areEqual(type2, ShortcutCategoryType.Accessibility.INSTANCE)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                iconSource = new IconSource(AccessibilityNewKt.getAccessibilityNew(Icons.INSTANCE.getDefault()), objArr3 == true ? 1 : 0, i);
            }
            arrayList.add(new ShortcutCategoryUi(string, iconSource, shortcutCategory));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055 A[PHI: r6 r7 r13 r14
  0x0055: PHI (r6v1 java.util.Iterator) = (r6v0 java.util.Iterator), (r6v2 java.util.Iterator) binds: [B:14:0x0048, B:28:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x0055: PHI (r7v1 java.lang.Iterable) = (r7v0 java.lang.Iterable), (r7v2 java.lang.Iterable) binds: [B:14:0x0048, B:28:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x0055: PHI (r13v3 java.util.List) = (r13v0 java.util.List), (r13v5 java.util.List) binds: [B:14:0x0048, B:28:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x0055: PHI (r14v5 int) = (r14v4 int), (r14v7 int) binds: [B:14:0x0048, B:28:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x009a -> B:23:0x009e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$excludeLauncherApp(com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel r12, java.util.List r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            r12.getClass()
            boolean r0 = r14 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$excludeLauncherApp$1
            if (r0 == 0) goto L16
            r0 = r14
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$excludeLauncherApp$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$excludeLauncherApp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$excludeLauncherApp$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$excludeLauncherApp$1
            r0.<init>(r12, r14)
        L1b:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L48
            if (r2 != r5) goto L42
            int r13 = r0.I$0
            java.lang.Object r2 = r0.L$4
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r2 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r2
            java.lang.Object r2 = r0.L$3
            java.lang.Object r6 = r0.L$2
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r0.L$1
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.lang.Object r8 = r0.L$0
            java.util.List r8 = (java.util.List) r8
            kotlin.ResultKt.throwOnFailure(r14)
            goto L9e
        L42:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r3
        L48:
            kotlin.ResultKt.throwOnFailure(r14)
            r14 = r13
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r2 = r14.iterator()
            r7 = r14
            r6 = r2
            r14 = r4
        L55:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto Lb0
            java.lang.Object r2 = r6.next()
            r8 = r2
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r8 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r8
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r9 = r8.getType()
            boolean r9 = r9 instanceof com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType.CurrentApp
            if (r9 == 0) goto Lac
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r9 = r8.getType()
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType$CurrentApp r9 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType.CurrentApp) r9
            java.lang.String r9 = r9.getPackageName()
            r0.L$0 = r13
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r10
            r0.L$2 = r6
            r0.L$3 = r2
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$4 = r8
            r0.I$0 = r14
            r0.I$1 = r4
            r0.label = r5
            kotlinx.coroutines.CoroutineDispatcher r8 = r12.backgroundDispatcher
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$isLauncherApp$2 r10 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$isLauncherApp$2
            r10.<init>(r12, r9, r3)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r10, r0)
            if (r8 != r1) goto L9a
            return r1
        L9a:
            r11 = r8
            r8 = r13
            r13 = r14
            r14 = r11
        L9e:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto Laa
            r14 = r13
            r13 = r8
            r8 = r5
            goto Lad
        Laa:
            r14 = r13
            r13 = r8
        Lac:
            r8 = r4
        Lad:
            if (r8 == 0) goto L55
            r3 = r2
        Lb0:
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r3 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r3
            if (r3 == 0) goto Lbb
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.List r12 = kotlin.collections.CollectionsKt___CollectionsKt.minus(r13, r3)
            return r12
        Lbb:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel.access$excludeLauncherApp(com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055 A[PHI: r6 r7 r13 r14
  0x0055: PHI (r6v1 java.util.Iterator) = (r6v0 java.util.Iterator), (r6v2 java.util.Iterator) binds: [B:14:0x0048, B:28:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x0055: PHI (r7v1 java.lang.Iterable) = (r7v0 java.lang.Iterable), (r7v2 java.lang.Iterable) binds: [B:14:0x0048, B:28:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x0055: PHI (r13v2 java.util.List) = (r13v0 java.util.List), (r13v4 java.util.List) binds: [B:14:0x0048, B:28:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x0055: PHI (r14v5 int) = (r14v4 int), (r14v7 int) binds: [B:14:0x0048, B:28:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x009a -> B:23:0x009e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$getDefaultSelectedCategory(com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel r12, java.util.List r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            r12.getClass()
            boolean r0 = r14 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$getDefaultSelectedCategory$1
            if (r0 == 0) goto L16
            r0 = r14
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$getDefaultSelectedCategory$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$getDefaultSelectedCategory$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$getDefaultSelectedCategory$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$getDefaultSelectedCategory$1
            r0.<init>(r12, r14)
        L1b:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L48
            if (r2 != r5) goto L42
            int r13 = r0.I$0
            java.lang.Object r2 = r0.L$4
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r2 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r2
            java.lang.Object r2 = r0.L$3
            java.lang.Object r6 = r0.L$2
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r0.L$1
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.lang.Object r8 = r0.L$0
            java.util.List r8 = (java.util.List) r8
            kotlin.ResultKt.throwOnFailure(r14)
            goto L9e
        L42:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r3
        L48:
            kotlin.ResultKt.throwOnFailure(r14)
            r14 = r13
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r2 = r14.iterator()
            r7 = r14
            r6 = r2
            r14 = r4
        L55:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto Lb0
            java.lang.Object r2 = r6.next()
            r8 = r2
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r8 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r8
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r9 = r8.getType()
            boolean r9 = r9 instanceof com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType.CurrentApp
            if (r9 == 0) goto Lac
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r9 = r8.getType()
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType$CurrentApp r9 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType.CurrentApp) r9
            java.lang.String r9 = r9.getPackageName()
            r0.L$0 = r13
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r10
            r0.L$2 = r6
            r0.L$3 = r2
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$4 = r8
            r0.I$0 = r14
            r0.I$1 = r4
            r0.label = r5
            kotlinx.coroutines.CoroutineDispatcher r8 = r12.backgroundDispatcher
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$isLauncherApp$2 r10 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$isLauncherApp$2
            r10.<init>(r12, r9, r3)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r10, r0)
            if (r8 != r1) goto L9a
            return r1
        L9a:
            r11 = r8
            r8 = r13
            r13 = r14
            r14 = r11
        L9e:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 != 0) goto Laa
            r14 = r13
            r13 = r8
            r8 = r5
            goto Lad
        Laa:
            r14 = r13
            r13 = r8
        Lac:
            r8 = r4
        Lad:
            if (r8 == 0) goto L55
            goto Lb1
        Lb0:
            r2 = r3
        Lb1:
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r2 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r2
            if (r2 == 0) goto Lbd
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r12 = r2.getType()
            if (r12 != 0) goto Lbc
            goto Lbd
        Lbc:
            return r12
        Lbd:
            java.lang.Object r12 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r13)
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r12 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r12
            if (r12 == 0) goto Lca
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r12 = r12.getType()
            return r12
        Lca:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel.access$getDefaultSelectedCategory(com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final StateFlow getShortcutsUiState() {
        return this.shortcutsUiState;
    }

    public final Flow getShouldShow() {
        return this.shouldShow;
    }

    public final void onSearchQueryChanged(String str) {
        this.searchQuery.setValue(str);
    }

    public final void onViewClosed() {
        this.stateInteractor.onViewClosed();
        this.searchQuery.setValue("");
        this.customizationModeInteractor.toggleCustomizationMode(false);
    }

    public final void toggleCustomizationMode(boolean z) {
        this.customizationModeInteractor.toggleCustomizationMode(z);
    }
}
