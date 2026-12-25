package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import android.content.ComponentName;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.R;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.FpQLMoldelWriter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.ArcLayoutManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLPreviewRecycleViewAdapter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLAppInfoListFragment;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLShortcutListFragment;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class FpQLSelectAppActivity$loadFpQLMenuPreviewApps$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Bundle $savedInstanceState;
    final /* synthetic */ ArrayList<ItemInfo> $tempPreviewAppList;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FpQLSelectAppActivity this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSelectAppActivity$loadFpQLMenuPreviewApps$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<ItemInfo> $tempPreviewAppList;
        int label;
        final /* synthetic */ FpQLSelectAppActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FpQLSelectAppActivity fpQLSelectAppActivity, ArrayList arrayList, Continuation continuation) {
            super(2, continuation);
            this.this$0 = fpQLSelectAppActivity;
            this.$tempPreviewAppList = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, this.$tempPreviewAppList, continuation);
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
            this.this$0.mMenuPreviewAppList.clear();
            this.this$0.mMenuPreviewAppList.addAll(this.$tempPreviewAppList);
            FpQLPreviewRecycleViewAdapter mFpQLPreviewItemAdapter = this.this$0.getMFpQLPreviewItemAdapter();
            if (mFpQLPreviewItemAdapter != null) {
                mFpQLPreviewItemAdapter.setMItemInfoList(this.this$0.mMenuPreviewAppList);
            }
            ProtectAppHelper companion = ProtectAppHelper.Companion.getInstance(this.this$0);
            FpQLPreviewRecycleViewAdapter mFpQLPreviewItemAdapter2 = this.this$0.getMFpQLPreviewItemAdapter();
            mFpQLPreviewItemAdapter2.getClass();
            companion.addListener(mFpQLPreviewItemAdapter2);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpQLSelectAppActivity-->loadFpQLMenuPreviewApps onPreviewDataLoaded");
            }
            FpQLShortcutListFragment fpQLShortcutListFragment = this.this$0.mFpQLShortcutListFragment;
            if (fpQLShortcutListFragment != null) {
                fpQLShortcutListFragment.refreshDisableAdapterItem();
            }
            FpQLAppInfoListFragment fpQLAppInfoListFragment = this.this$0.mFpQLAppInfoListFragment;
            if (fpQLAppInfoListFragment != null) {
                fpQLAppInfoListFragment.refreshDisableAdapterItem();
            }
            FpQLSelectAppActivity.access$initFpQLMenuRecycleView(this.this$0);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FpQLSelectAppActivity$loadFpQLMenuPreviewApps$1(FpQLSelectAppActivity fpQLSelectAppActivity, Bundle bundle, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fpQLSelectAppActivity;
        this.$savedInstanceState = bundle;
        this.$tempPreviewAppList = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FpQLSelectAppActivity$loadFpQLMenuPreviewApps$1(this.this$0, this.$savedInstanceState, this.$tempPreviewAppList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FpQLSelectAppActivity$loadFpQLMenuPreviewApps$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        ArrayList<ItemInfo> allItemFromProvider;
        ArrayList<ItemInfo> arrayList;
        int i;
        String className;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        int i3 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            FpQLSelectAppActivity fpQLSelectAppActivity = this.this$0;
            fpQLSelectAppActivity.mFpQLMoldelWriter = new FpQLMoldelWriter(fpQLSelectAppActivity);
            ArrayList<ItemInfo> parcelableArrayListExtra = this.this$0.getIntent().getParcelableArrayListExtra("setttings_item_list");
            this.this$0.isFromQuickContainer = parcelableArrayListExtra != null ? parcelableArrayListExtra.isEmpty() : true;
            Bundle bundle = this.$savedInstanceState;
            ArrayList<ItemInfo> parcelableArrayList = bundle != null ? bundle.getParcelableArrayList("select_saved_item") : null;
            ArrayList<ItemInfo> arrayList2 = this.$tempPreviewAppList;
            FpQLSelectAppActivity fpQLSelectAppActivity2 = this.this$0;
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                allItemFromProvider = parcelableArrayList;
            } else if (fpQLSelectAppActivity2.isFromQuickContainer) {
                FpQLMoldelWriter fpQLMoldelWriter = fpQLSelectAppActivity2.mFpQLMoldelWriter;
                fpQLMoldelWriter.getClass();
                allItemFromProvider = fpQLMoldelWriter.getAllItemFromProvider();
            } else {
                allItemFromProvider = parcelableArrayListExtra;
            }
            if (allItemFromProvider != null) {
                int size = allItemFromProvider.size();
                int i4 = 0;
                while (i4 < size) {
                    ItemInfo itemInfo = allItemFromProvider.get(i4);
                    ItemInfo itemInfo2 = itemInfo;
                    boolean z = i3;
                    itemInfo2.setClone(Boxing.boxBoolean(OplusMultiAppManager.getInstance().isMultiAppUserId(itemInfo2.getUserId())));
                    if (itemInfo2.getViewType() != 0) {
                        FpQLHelper.Companion companion = FpQLHelper.Companion;
                        arrayList = parcelableArrayListExtra;
                        if (!companion.getInstance(fpQLSelectAppActivity2).isAppUnavailable(itemInfo2.getPackageName(), itemInfo2.getClassName(), Intrinsics.areEqual(itemInfo2.isClone(), Boxing.boxBoolean(z)), itemInfo2.getUserId())) {
                            if (!TextUtils.isEmpty(itemInfo2.getShortcutId())) {
                                FpQLHelper companion2 = companion.getInstance(fpQLSelectAppActivity2);
                                String packageName = itemInfo2.getPackageName();
                                if (!companion2.isShortcutUnavailable((packageName == null || (className = itemInfo2.getClassName()) == null) ? null : new ComponentName(packageName, className), itemInfo2.getShortcutId())) {
                                }
                            }
                            itemInfo2.setAppIcon(companion.getInstance(fpQLSelectAppActivity2).getIconByItemInfo(itemInfo2));
                            if (itemInfo2.getViewType() == 4 || itemInfo2.getViewType() == 3) {
                                i = 2;
                            } else {
                                i = 2;
                                if (itemInfo2.getViewType() == 2) {
                                }
                                itemInfo2.setViewAction(i);
                                itemInfo2.setTitle("");
                            }
                            itemInfo2.setShortcutIcon(companion.getInstance(fpQLSelectAppActivity2).getAppIcon(itemInfo2.getPackageName()));
                            itemInfo2.setViewAction(i);
                            itemInfo2.setTitle("");
                        }
                        arrayList2.remove(i4);
                        arrayList2.add(i4, itemInfo);
                        i4++;
                        i3 = z ? 1 : 0;
                        parcelableArrayListExtra = arrayList;
                    } else {
                        arrayList = parcelableArrayListExtra;
                    }
                    itemInfo = new ItemInfo(0, i4);
                    arrayList2.remove(i4);
                    arrayList2.add(i4, itemInfo);
                    i4++;
                    i3 = z ? 1 : 0;
                    parcelableArrayListExtra = arrayList;
                }
            }
            ArrayList<ItemInfo> arrayList3 = parcelableArrayListExtra;
            int i5 = i3;
            Resources resources = fpQLSelectAppActivity2.getResources();
            ArcLayoutManager arcLayoutManager = new ArcLayoutManager();
            if (resources != null) {
                int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.kgd_fp_ql_recycler_view_width);
                int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.kgd_ql_app_item_margin_center);
                int dimensionPixelOffset3 = resources.getDimensionPixelOffset(R.dimen.kgd_ql_app_item_margin_top);
                Path path = new Path();
                int i6 = dimensionPixelOffset / 2;
                path.addArc(new RectF(i6 - dimensionPixelOffset2, dimensionPixelOffset3, i6 + dimensionPixelOffset2, (dimensionPixelOffset2 * 2) + dimensionPixelOffset3), 180.0f, 180.0f);
                arcLayoutManager.mKeyFrames = new ArcLayoutManager.KeyFrames(path);
            }
            fpQLSelectAppActivity2.mArcLayoutManager = arcLayoutManager;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$tempPreviewAppList, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList3);
            this.L$1 = SpillingKt.nullOutSpilledVariable(parcelableArrayList);
            this.label = i5;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
