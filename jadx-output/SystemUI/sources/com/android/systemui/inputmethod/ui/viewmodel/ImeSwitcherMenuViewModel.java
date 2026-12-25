package com.android.systemui.inputmethod.ui.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.internal.inputmethod.IImeSwitcherMenu;
import com.android.systemui.Dumpable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.IconKt;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.inputmethod.domain.interactor.ImeSwitcherMenuInteractor;
import com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel;
import com.android.systemui.lifecycle.Activatable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ImeSwitcherMenuViewModel implements Activatable, Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ImeSwitcherMenuViewModel";
    private final Context context;
    private final DumpManager dumpManager;
    private final String dumpName;
    private final ImeSwitcherMenuInteractor interactor;
    public final int userId;
    private final MutableState settingsButtonAction = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final SnapshotStateList menuItems = SnapshotStateKt.mutableStateListOf();
    private final MutableIntState selectedIndex = SnapshotIntStateKt.mutableIntStateOf(-1);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ImeSwitcherMenuViewModel create(Context context, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MenuItem {
        public final boolean hasDivider;
        public final boolean hasHeader;
        private final String imeId;
        private final CharSequence imeName;
        private final CharSequence layoutName;
        private final Icon subtypeIcon;
        public final int subtypeIndex;
        private final CharSequence subtypeName;
        private final CharSequence subtypeShortLabel;

        public MenuItem(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Icon icon, CharSequence charSequence4, String str, int i, boolean z, boolean z2) {
            this.imeName = charSequence;
            this.subtypeName = charSequence2;
            this.subtypeShortLabel = charSequence3;
            this.subtypeIcon = icon;
            this.layoutName = charSequence4;
            this.imeId = str;
            this.subtypeIndex = i;
            this.hasDivider = z;
            this.hasHeader = z2;
        }

        public final CharSequence component1() {
            return this.imeName;
        }

        public final CharSequence component2() {
            return this.subtypeName;
        }

        public final CharSequence component3() {
            return this.subtypeShortLabel;
        }

        public final Icon component4() {
            return this.subtypeIcon;
        }

        public final CharSequence component5() {
            return this.layoutName;
        }

        public final String component6() {
            return this.imeId;
        }

        public final MenuItem copy(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Icon icon, CharSequence charSequence4, String str, int i, boolean z, boolean z2) {
            return new MenuItem(charSequence, charSequence2, charSequence3, icon, charSequence4, str, i, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MenuItem)) {
                return false;
            }
            MenuItem menuItem = (MenuItem) obj;
            return Intrinsics.areEqual(this.imeName, menuItem.imeName) && Intrinsics.areEqual(this.subtypeName, menuItem.subtypeName) && Intrinsics.areEqual(this.subtypeShortLabel, menuItem.subtypeShortLabel) && Intrinsics.areEqual(this.subtypeIcon, menuItem.subtypeIcon) && Intrinsics.areEqual(this.layoutName, menuItem.layoutName) && Intrinsics.areEqual(this.imeId, menuItem.imeId) && this.subtypeIndex == menuItem.subtypeIndex && this.hasDivider == menuItem.hasDivider && this.hasHeader == menuItem.hasHeader;
        }

        public final boolean getHasDivider() {
            return this.hasDivider;
        }

        public final boolean getHasHeader() {
            return this.hasHeader;
        }

        public final String getImeId() {
            return this.imeId;
        }

        public final CharSequence getImeName() {
            return this.imeName;
        }

        public final CharSequence getLayoutName() {
            return this.layoutName;
        }

        public final Icon getSubtypeIcon() {
            return this.subtypeIcon;
        }

        public final int getSubtypeIndex() {
            return this.subtypeIndex;
        }

        public final CharSequence getSubtypeName() {
            return this.subtypeName;
        }

        public final CharSequence getSubtypeShortLabel() {
            return this.subtypeShortLabel;
        }

        public final int hashCode() {
            int iHashCode = this.imeName.hashCode() * 31;
            CharSequence charSequence = this.subtypeName;
            int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.subtypeShortLabel;
            int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            Icon icon = this.subtypeIcon;
            int iHashCode4 = (iHashCode3 + (icon == null ? 0 : icon.hashCode())) * 31;
            CharSequence charSequence3 = this.layoutName;
            return Boolean.hashCode(this.hasHeader) + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.subtypeIndex, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode4 + (charSequence3 != null ? charSequence3.hashCode() : 0)) * 31, 31, this.imeId), 31), 31, this.hasDivider);
        }

        public String toString() {
            CharSequence charSequence = this.imeName;
            CharSequence charSequence2 = this.subtypeName;
            CharSequence charSequence3 = this.subtypeShortLabel;
            Icon icon = this.subtypeIcon;
            CharSequence charSequence4 = this.layoutName;
            String str = this.imeId;
            StringBuilder sb = new StringBuilder("MenuItem(imeName=");
            sb.append((Object) charSequence);
            sb.append(", subtypeName=");
            sb.append((Object) charSequence2);
            sb.append(", subtypeShortLabel=");
            sb.append((Object) charSequence3);
            sb.append(", subtypeIcon=");
            sb.append(icon);
            sb.append(", layoutName=");
            sb.append((Object) charSequence4);
            sb.append(", imeId=");
            sb.append(str);
            sb.append(", subtypeIndex=");
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(this.subtypeIndex, ", hasDivider=", ", hasHeader=", sb, this.hasDivider);
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.hasHeader);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$activate$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ImeSwitcherMenuViewModel.this.activate(this);
        }
    }

    public static Unit $r8$lambda$ich97xMAYA_Ofh6b2ltDfQlaAIc(ImeSwitcherMenuViewModel imeSwitcherMenuViewModel, Intent intent, int i) {
        imeSwitcherMenuViewModel.context.startActivityAsUser(intent, UserHandle.of(i));
        return Unit.INSTANCE;
    }

    public ImeSwitcherMenuViewModel(Context context, int i, ImeSwitcherMenuInteractor imeSwitcherMenuInteractor, DumpManager dumpManager) {
        this.context = context;
        this.userId = i;
        this.interactor = imeSwitcherMenuInteractor;
        this.dumpManager = dumpManager;
        this.dumpName = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "ImeSwitcherMenuViewModel_u");
        updateState(imeSwitcherMenuInteractor.getModel(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.Activatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object activate(kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$activate$1 r0 = (com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$activate$1 r0 = new com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$activate$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            int r3 = r7.userId
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L2e
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L2e:
            java.lang.Object r1 = r0.L$1
            com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$activate$listener$1 r1 = (com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$activate$listener$1) r1
            java.lang.Object r0 = r0.L$0
            com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel r0 = (com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L3a
            goto L7b
        L3a:
            r8 = move-exception
            goto L83
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.inputmethod.domain.interactor.ImeSwitcherMenuInteractor r8 = r7.interactor
            com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel r8 = r8.getModel(r3)
            r7.updateState(r8)
            com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$activate$listener$1 r2 = new com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$activate$listener$1
            r2.<init>()
            r2.this$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.inputmethod.domain.interactor.ImeSwitcherMenuInteractor r5 = r7.interactor     // Catch: java.lang.Throwable -> L81
            r5.registerModelChangeListener(r2)     // Catch: java.lang.Throwable -> L81
            com.android.systemui.inputmethod.domain.interactor.ImeSwitcherMenuInteractor r5 = r7.interactor     // Catch: java.lang.Throwable -> L81
            android.content.Context r6 = r7.context     // Catch: java.lang.Throwable -> L81
            int r6 = r6.getDisplayId()     // Catch: java.lang.Throwable -> L81
            r5.onVisibilityChanged(r6, r3, r4)     // Catch: java.lang.Throwable -> L81
            com.android.systemui.dump.DumpManager r5 = r7.dumpManager     // Catch: java.lang.Throwable -> L81
            java.lang.String r6 = r7.dumpName     // Catch: java.lang.Throwable -> L81
            r5.registerNormalDumpable(r6, r7)     // Catch: java.lang.Throwable -> L81
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Throwable -> L81
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L81
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L81
            r0.label = r4     // Catch: java.lang.Throwable -> L81
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.awaitCancellation(r0)     // Catch: java.lang.Throwable -> L81
            if (r8 != r1) goto L7a
            return r1
        L7a:
            r1 = r2
        L7b:
            kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L3a
            r8.<init>()     // Catch: java.lang.Throwable -> L3a
            throw r8     // Catch: java.lang.Throwable -> L3a
        L81:
            r8 = move-exception
            r1 = r2
        L83:
            com.android.systemui.inputmethod.domain.interactor.ImeSwitcherMenuInteractor r0 = r7.interactor
            r0.unregisterModelChangeListener(r1)
            com.android.systemui.inputmethod.domain.interactor.ImeSwitcherMenuInteractor r0 = r7.interactor
            android.content.Context r1 = r7.context
            int r1 = r1.getDisplayId()
            r2 = 0
            r0.onVisibilityChanged(r1, r3, r2)
            com.android.systemui.dump.DumpManager r0 = r7.dumpManager
            java.lang.String r7 = r7.dumpName
            r0.unregisterDumpable(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel.activate(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006e, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0077, code lost:
    
        throw r5;
     */
    @Override // com.android.systemui.Dumpable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dump(java.io.PrintWriter r6, java.lang.String[] r7) {
        /*
            r5 = this;
            java.lang.String r7 = "selectedIndex: "
            android.util.IndentingPrintWriter r6 = com.android.systemui.util.DumpUtilsKt.asIndenting(r6)
            android.content.Context r0 = r5.context
            int r0 = r0.getDisplayId()
            java.lang.String r1 = " displayId: "
            java.lang.String r2 = ")"
            java.lang.String r3 = "ImeSwitcherMenuViewModel (userId: "
            int r4 = r5.userId
            java.lang.String r0 = androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0.m(r3, r4, r0, r1, r2)
            java.io.PrintWriter r0 = r6.append(r0)
            java.lang.String r1 = ":"
            r0.println(r1)
            r6.increaseIndent()
            androidx.compose.runtime.MutableIntState r0 = r5.selectedIndex     // Catch: java.lang.Throwable -> L6e
            androidx.compose.runtime.SnapshotMutableIntStateImpl r0 = (androidx.compose.runtime.SnapshotMutableIntStateImpl) r0     // Catch: java.lang.Throwable -> L6e
            int r0 = r0.getIntValue()     // Catch: java.lang.Throwable -> L6e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6e
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L6e
            r1.append(r0)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r7 = r1.toString()     // Catch: java.lang.Throwable -> L6e
            r6.println(r7)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r7 = "menuItems"
            androidx.compose.runtime.snapshots.SnapshotStateList r5 = r5.menuItems     // Catch: java.lang.Throwable -> L6e
            java.io.PrintWriter r7 = r6.append(r7)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r0 = ": "
            java.io.PrintWriter r7 = r7.append(r0)     // Catch: java.lang.Throwable -> L6e
            int r0 = r5.size()     // Catch: java.lang.Throwable -> L6e
            r7.println(r0)     // Catch: java.lang.Throwable -> L6e
            r6.increaseIndent()     // Catch: java.lang.Throwable -> L6e
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L65
        L57:
            boolean r7 = r5.hasNext()     // Catch: java.lang.Throwable -> L65
            if (r7 == 0) goto L67
            java.lang.Object r7 = r5.next()     // Catch: java.lang.Throwable -> L65
            r6.println(r7)     // Catch: java.lang.Throwable -> L65
            goto L57
        L65:
            r5 = move-exception
            goto L70
        L67:
            r6.decreaseIndent()     // Catch: java.lang.Throwable -> L6e
            r6.decreaseIndent()
            return
        L6e:
            r5 = move-exception
            goto L74
        L70:
            r6.decreaseIndent()     // Catch: java.lang.Throwable -> L6e
            throw r5     // Catch: java.lang.Throwable -> L6e
        L74:
            r6.decreaseIndent()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel.dump(java.io.PrintWriter, java.lang.String[]):void");
    }

    public final SnapshotStateList getMenuItems() {
        return this.menuItems;
    }

    public final MutableIntState getSelectedIndex() {
        return this.selectedIndex;
    }

    public final MutableState getSettingsButtonAction() {
        return this.settingsButtonAction;
    }

    public final void onImeAndSubtypeSelected(String str, int i) {
        this.interactor.onImeAndSubtypeSelected(str, i, this.userId);
    }

    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.android.systemui.common.shared.model.ContentDescription$Loaded, java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void updateState(ImeSwitcherMenuModel imeSwitcherMenuModel) {
        boolean z;
        boolean z2;
        String str;
        Drawable drawableLoadDrawable;
        if (imeSwitcherMenuModel == null) {
            return;
        }
        Companion companion = Companion;
        Context context = this.context;
        List<IImeSwitcherMenu.Item> items = imeSwitcherMenuModel.getItems();
        companion.getClass();
        ArrayList arrayList = new ArrayList();
        ?? r6 = 0;
        if (!items.isEmpty()) {
            String str2 = ((IImeSwitcherMenu.Item) CollectionsKt___CollectionsKt.last((List) items)).imeId;
            int size = items.size();
            int i = 0;
            boolean z3 = true;
            while (i < size) {
                IImeSwitcherMenu.Item item = items.get(i);
                if (Intrinsics.areEqual(item.imeId, str2)) {
                    z = false;
                    z2 = false;
                } else {
                    boolean z4 = !z3;
                    IImeSwitcherMenu.Item item2 = (IImeSwitcherMenu.Item) CollectionsKt___CollectionsKt.getOrNull(items, i + 1);
                    z = z4;
                    z2 = item.subtypeName != null || Intrinsics.areEqual(item.imeId, item2 != null ? item2.imeId : r6);
                    str2 = item.imeId;
                    z3 = false;
                }
                arrayList.add(new MenuItem(item.imeName, item.subtypeName, item.subtypeShortLabel, (item.subtypeIconResId == 0 || (str = item.imePackageName) == null || str.length() == 0 || (drawableLoadDrawable = android.graphics.drawable.Icon.createWithResource(item.imePackageName, item.subtypeIconResId).loadDrawable(context)) == null) ? r6 : IconKt.asIcon$default(drawableLoadDrawable, r6, r6, r6, 7), item.layoutName, item.imeId, item.subtypeIndex, z, z2));
                i++;
                r6 = 0;
            }
        }
        this.menuItems.clear();
        this.menuItems.addAll(arrayList);
        MutableIntState mutableIntState = this.selectedIndex;
        Companion companion2 = Companion;
        String selectedImeId = imeSwitcherMenuModel.getSelectedImeId();
        int selectedSubtypeIndex = imeSwitcherMenuModel.getSelectedSubtypeIndex();
        companion2.getClass();
        int size2 = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                i2 = -1;
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            MenuItem menuItem = (MenuItem) obj;
            if (Intrinsics.areEqual(menuItem.getImeId(), selectedImeId) && ((menuItem.getSubtypeIndex() == 0 && selectedSubtypeIndex == -1) || menuItem.getSubtypeIndex() == -1 || menuItem.getSubtypeIndex() == selectedSubtypeIndex)) {
                break;
            } else {
                i2++;
            }
        }
        ((SnapshotMutableIntStateImpl) mutableIntState).setIntValue(i2);
        Intent selectedImeSettingsIntent = imeSwitcherMenuModel.getSelectedImeSettingsIntent();
        boolean z5 = imeSwitcherMenuModel.isScreenLocked;
        if (selectedImeSettingsIntent != null && !z5) {
            ImeSwitcherMenuInteractor imeSwitcherMenuInteractor = this.interactor;
            int i4 = this.userId;
            if (imeSwitcherMenuInteractor.shouldShowSettingsButton(i4)) {
                selectedImeSettingsIntent.setFlags(268435456);
                MutableState mutableState = this.settingsButtonAction;
                ImeSwitcherMenuViewModel$$ExternalSyntheticLambda0 imeSwitcherMenuViewModel$$ExternalSyntheticLambda0 = new ImeSwitcherMenuViewModel$$ExternalSyntheticLambda0();
                imeSwitcherMenuViewModel$$ExternalSyntheticLambda0.f$0 = this;
                imeSwitcherMenuViewModel$$ExternalSyntheticLambda0.f$1 = selectedImeSettingsIntent;
                imeSwitcherMenuViewModel$$ExternalSyntheticLambda0.f$2 = i4;
                VarHandle.storeStoreFence();
                mutableState.setValue(imeSwitcherMenuViewModel$$ExternalSyntheticLambda0);
                return;
            }
        }
        this.settingsButtonAction.setValue(null);
    }
}
