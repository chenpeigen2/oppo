package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLSettingRecyclerViewAdapter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class FpQLSettingsActivity$updateChangedPreviewApps$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ArrayList<ItemInfo> $newItemInfos;
    int label;
    final /* synthetic */ FpQLSettingsActivity this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity$updateChangedPreviewApps$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<ItemInfo> $newItemInfos;
        int label;
        final /* synthetic */ FpQLSettingsActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ArrayList arrayList, FpQLSettingsActivity fpQLSettingsActivity, Continuation continuation) {
            super(2, continuation);
            this.$newItemInfos = arrayList;
            this.this$0 = fpQLSettingsActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$newItemInfos, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            int size = this.$newItemInfos.size();
            for (int i = 0; i < size; i++) {
                ItemInfo itemInfo = this.$newItemInfos.get(i);
                FpQLHelper.Companion companion = FpQLHelper.Companion;
                itemInfo.setAppIcon(companion.getInstance(this.this$0).getIconByItemInfo(itemInfo));
                itemInfo.setClone(Boxing.boxBoolean(OplusMultiAppManager.getInstance().isMultiAppUserId(itemInfo.getUserId())));
                if (itemInfo.getViewType() == 4 || itemInfo.getViewType() == 3 || itemInfo.getViewType() == 2) {
                    itemInfo.setShortcutIcon(companion.getInstance(this.this$0).getAppIcon(itemInfo.getPackageName()));
                }
                itemInfo.setViewAction(0);
                itemInfo.setTitle("");
                this.this$0.mPreviewAdapterList.set(i, itemInfo);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity$updateChangedPreviewApps$2$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ FpQLSettingsActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FpQLSettingsActivity fpQLSettingsActivity, Continuation continuation) {
            super(2, continuation);
            this.this$0 = fpQLSettingsActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            FpQLSettingRecyclerViewAdapter fpQLSettingRecyclerViewAdapter = this.this$0.mSettingPreviewAdapter;
            if (fpQLSettingRecyclerViewAdapter != null) {
                fpQLSettingRecyclerViewAdapter.notifyDataSetChanged();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FpQLSettingsActivity$updateChangedPreviewApps$2(ArrayList arrayList, FpQLSettingsActivity fpQLSettingsActivity, Continuation continuation) {
        super(2, continuation);
        this.$newItemInfos = arrayList;
        this.this$0 = fpQLSettingsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FpQLSettingsActivity$updateChangedPreviewApps$2(this.$newItemInfos, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FpQLSettingsActivity$updateChangedPreviewApps$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4b
        L13:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L37
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity$updateChangedPreviewApps$2$1 r1 = new com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity$updateChangedPreviewApps$2$1
            java.util.ArrayList<com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo> r5 = r7.$newItemInfos
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity r6 = r7.this$0
            r1.<init>(r5, r6, r2)
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7)
            if (r8 != r0) goto L37
            goto L4a
        L37:
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity$updateChangedPreviewApps$2$2 r1 = new com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity$updateChangedPreviewApps$2$2
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity r4 = r7.this$0
            r1.<init>(r4, r2)
            r7.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7)
            if (r7 != r0) goto L4b
        L4a:
            return r0
        L4b:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity$updateChangedPreviewApps$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
