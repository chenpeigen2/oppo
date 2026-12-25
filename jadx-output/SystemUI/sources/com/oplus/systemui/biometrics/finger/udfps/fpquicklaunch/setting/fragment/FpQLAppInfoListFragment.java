package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment;

import android.content.pm.LauncherActivityInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.util.Log;
import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfoKey;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLAdapterItem;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLFragmentRecycleViewAdapter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper;
import com.oplus.wrapper.content.pm.UserInfo;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLAppInfoListFragment extends FpQLItemFragment {
    private final String TAG = "FpQLAppInfoListFragment";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RecycleViewCacheExtension extends RecyclerView.ViewCacheExtension {
        public /* synthetic */ FpQLAppInfoListFragment this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.ViewCacheExtension
        public View getViewForPositionAndType(RecyclerView.Recycler recycler, int i, int i2) {
            FpQLFragmentRecycleViewAdapter mFpQLFragmentRecycleViewAdapter;
            if (i2 != 1 || (mFpQLFragmentRecycleViewAdapter = this.this$0.getMFpQLFragmentRecycleViewAdapter()) == null || mFpQLFragmentRecycleViewAdapter.getMViewCache().size() <= 0) {
                return null;
            }
            return mFpQLFragmentRecycleViewAdapter.getMViewCache().get(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLAppInfoListFragment$loadApps$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FpQLAppInfoListFragment.this.loadApps(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLAppInfoListFragment$loadApps$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FpQLAppInfoListFragment.this.new AnonymousClass2(continuation);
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
            FpQLAppInfoListFragment.this.hideLoadingLayout();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLAppInfoListFragment$loadApps$5, reason: invalid class name */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<FpQLAdapterItem> $allIncludeRecommendItems;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(List list, Continuation continuation) {
            super(2, continuation);
            this.$allIncludeRecommendItems = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FpQLAppInfoListFragment.this.new AnonymousClass5(this.$allIncludeRecommendItems, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            FpQLAppInfoListFragment.this.setList(this.$allIncludeRecommendItems);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLAppInfoListFragment$onProtectListUpdate$3, reason: invalid class name */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ ArrayList $copyAdapterList;
        public /* synthetic */ FpQLAppInfoListFragment this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.getMAdapterList().clear();
            this.this$0.getMAdapterList().addAll(this.$copyAdapterList);
            FpQLFragmentRecycleViewAdapter mFpQLFragmentRecycleViewAdapter = this.this$0.getMFpQLFragmentRecycleViewAdapter();
            if (mFpQLFragmentRecycleViewAdapter != null) {
                mFpQLFragmentRecycleViewAdapter.notifyDataSetChanged();
            }
        }
    }

    public final void getActivityInfo(List list) {
        FragmentActivity activity = getActivity();
        List<LauncherActivityInfo> activityList = activity != null ? FpQLHelper.Companion.getInstance(activity).getActivityList(null, Process.myUserHandle()) : null;
        List<LauncherActivityInfo> list2 = activityList;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        for (LauncherActivityInfo launcherActivityInfo : activityList) {
            ItemInfo itemInfo = new ItemInfo(1, 0);
            String str = launcherActivityInfo.getApplicationInfo().packageName;
            String className = launcherActivityInfo.getComponentName().getClassName();
            ProtectAppHelper companion = ProtectAppHelper.Companion.getInstance(getMContext());
            str.getClass();
            if (companion.isHidden(str, false, 0)) {
                String str2 = this.TAG;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
                    sbM16m.append("load  App packageName " + str + " is protect");
                    Log.d("SystemUi--Keyguard", sbM16m.toString());
                }
            } else if (FpQLHelper.Companion.getInstance(getMContext()).isAppDisableForBlacklist(str, className)) {
                String str3 = this.TAG;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(str3, LogUtil.SEPARATOR);
                    sbM16m2.append("load App packageName " + str + " is disable");
                    Log.d("SystemUi--Keyguard", sbM16m2.toString());
                }
            } else if (isRecommendApp(str)) {
                String str4 = this.TAG;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    StringBuilder sbM16m3 = Bundler$$ExternalSyntheticOutline0.m16m(str4, LogUtil.SEPARATOR);
                    sbM16m3.append("load App RecommendApp ".concat(str));
                    Log.d("SystemUi--Keyguard", sbM16m3.toString());
                }
            } else {
                itemInfo.setPackageName(str);
                itemInfo.setClassName(className);
                itemInfo.setComponentName(launcherActivityInfo.getComponentName());
                itemInfo.setAppIcon(launcherActivityInfo.getIcon(getMDensity()));
                itemInfo.setTitle(launcherActivityInfo.getLabel().toString());
                itemInfo.setUserId(launcherActivityInfo.getUser().getIdentifier());
                FpQLAdapterItem fpQLAdapterItemAsApp = FpQLAdapterItem.Companion.asApp(itemInfo);
                fpQLAdapterItemAsApp.setAdapterViewType(1);
                String title = itemInfo.getTitle();
                title.getClass();
                fpQLAdapterItemAsApp.setAppCategoryTitle(title);
                list.add(fpQLAdapterItemAsApp);
            }
        }
    }

    public final void getMultiActivityInfo(List list) {
        boolean zIsSystem = Process.myUserHandle().isSystem();
        List<UserInfo> multiAppUserInfoList = OplusMultiAppManager.getInstance().getMultiAppUserInfoList();
        if (multiAppUserInfoList.isEmpty() || !zIsSystem) {
            return;
        }
        for (UserInfo userInfo : multiAppUserInfoList) {
            FragmentActivity activity = getActivity();
            List<LauncherActivityInfo> activityList = activity != null ? FpQLHelper.Companion.getInstance(activity).getActivityList(null, userInfo.getUserHandle()) : null;
            List<LauncherActivityInfo> list2 = activityList;
            if (list2 != null && !list2.isEmpty()) {
                for (LauncherActivityInfo launcherActivityInfo : activityList) {
                    ItemInfo itemInfo = new ItemInfo(1, 0);
                    String str = launcherActivityInfo.getApplicationInfo().packageName;
                    String className = launcherActivityInfo.getComponentName().getClassName();
                    ProtectAppHelper companion = ProtectAppHelper.Companion.getInstance(getMContext());
                    str.getClass();
                    if (companion.isHidden(str, true, userInfo.getId())) {
                        String str2 = this.TAG;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
                            sbM16m.append("load multiActivity packageName " + str + " is protect");
                            Log.d("SystemUi--Keyguard", sbM16m.toString());
                        }
                    } else if (FpQLHelper.Companion.getInstance(getMContext()).isAppDisableForBlacklist(str, className)) {
                        String str3 = this.TAG;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(str3, LogUtil.SEPARATOR);
                            sbM16m2.append("load multiActivity packageName " + str + " is disable");
                            Log.d("SystemUi--Keyguard", sbM16m2.toString());
                        }
                    } else {
                        itemInfo.setPackageName(str);
                        itemInfo.setClassName(className);
                        itemInfo.setComponentName(launcherActivityInfo.getComponentName());
                        itemInfo.setAppIcon(launcherActivityInfo.getIcon(getMDensity()));
                        itemInfo.setTitle(OplusMultiAppManager.getInstance().getMultiAppAlias(str, userInfo.getId()));
                        itemInfo.setUserId(userInfo.getId());
                        itemInfo.setClone(Boolean.TRUE);
                        FpQLAdapterItem fpQLAdapterItemAsApp = FpQLAdapterItem.Companion.asApp(itemInfo);
                        fpQLAdapterItemAsApp.setAdapterViewType(1);
                        String title = itemInfo.getTitle();
                        title.getClass();
                        fpQLAdapterItemAsApp.setAppCategoryTitle(title);
                        list.add(fpQLAdapterItemAsApp);
                    }
                }
            }
        }
    }

    public final boolean isRecommendApp(String str) {
        FeatureOption.INSTANCE.getClass();
        String[] stringArray = FeatureOption.isExpRegion() ? getMContext().getResources().getStringArray(R.array.fp_ql_default_recommend_app_exp) : getMContext().getResources().getStringArray(R.array.fp_ql_default_recommend_app);
        stringArray.getClass();
        if (stringArray.length == 0) {
            return false;
        }
        return ArraysKt___ArraysJvmKt.asList(stringArray).contains(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLItemFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadApps(kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLAppInfoListFragment.loadApps(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ArrayList loadRecommendApp() {
        ArrayList arrayList = new ArrayList();
        FeatureOption.INSTANCE.getClass();
        String[] stringArray = FeatureOption.isExpRegion() ? getMContext().getResources().getStringArray(R.array.fp_ql_default_recommend_app_exp) : getMContext().getResources().getStringArray(R.array.fp_ql_default_recommend_app);
        stringArray.getClass();
        if (stringArray.length != 0) {
            arrayList.add(FpQLAdapterItem.Companion.asRecommend());
            int length = stringArray.length;
            for (int i = 0; i < length; i++) {
                if (ProtectAppHelper.Companion.getInstance(getMContext()).isHidden(stringArray[i], false, 0)) {
                    String str = this.TAG;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                        sbM16m.append("loadRecommendApp packageName " + stringArray[i] + " is protect");
                        Log.d("SystemUi--Keyguard", sbM16m.toString());
                    }
                } else {
                    FpQLHelper.Companion companion = FpQLHelper.Companion;
                    if (companion.getInstance(getMContext()).isAppDisableForBlacklist(stringArray[i], "")) {
                        String str2 = this.TAG;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
                            sbM16m2.append("loadRecommendApp packageName " + stringArray[i] + " is disable");
                            Log.d("SystemUi--Keyguard", sbM16m2.toString());
                        }
                    } else {
                        FragmentActivity activity = getActivity();
                        ItemInfo itemInfoByPkg = activity != null ? companion.getInstance(activity).getItemInfoByPkg(stringArray[i]) : null;
                        if (itemInfoByPkg != null) {
                            FpQLAdapterItem fpQLAdapterItemAsApp = FpQLAdapterItem.Companion.asApp(itemInfoByPkg);
                            fpQLAdapterItemAsApp.setAdapterViewType(1);
                            String title = itemInfoByPkg.getTitle();
                            title.getClass();
                            fpQLAdapterItemAsApp.setAppCategoryTitle(title);
                            arrayList.add(fpQLAdapterItemAsApp);
                            String str3 = this.TAG;
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                StringBuilder sbM16m3 = Bundler$$ExternalSyntheticOutline0.m16m(str3, LogUtil.SEPARATOR);
                                ItemInfo itemInfo = fpQLAdapterItemAsApp.getItemInfo();
                                ItemInfoKey itemKey = itemInfo != null ? itemInfo.getItemKey() : null;
                                sbM16m3.append("fpQLAdapterItem.itemInfo?.getItemKey() " + itemKey + " positon  " + (arrayList.size() - 1));
                                Log.d("SystemUi--Keyguard", sbM16m3.toString());
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper.ProtectListener
    public final void onProtectListUpdate() {
        if (getMAdapterList().isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = getMAdapterList().size();
        for (int i = 0; i < size; i++) {
            CopyOnWriteArrayList<FpQLAdapterItem> mAdapterList = getMAdapterList();
            mAdapterList.getClass();
            FpQLAdapterItem fpQLAdapterItem = mAdapterList.get(i);
            if (fpQLAdapterItem.getAdapterViewType() == 1) {
                ItemInfo itemInfo = fpQLAdapterItem.getItemInfo();
                String packageName = itemInfo != null ? itemInfo.getPackageName() : null;
                ItemInfo itemInfo2 = fpQLAdapterItem.getItemInfo();
                Boolean boolIsClone = itemInfo2 != null ? itemInfo2.isClone() : null;
                ItemInfo itemInfo3 = fpQLAdapterItem.getItemInfo();
                Integer numValueOf = itemInfo3 != null ? Integer.valueOf(itemInfo3.getUserId()) : null;
                if (packageName == null || boolIsClone == null || numValueOf == null) {
                    String str = this.TAG;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                        sbM16m.append("onProtectListUpdate skip item due to null fields: pkg=" + packageName + ", isClone=" + boolIsClone + ", userId=" + numValueOf);
                        Log.d("SystemUi--Keyguard", sbM16m.toString());
                    }
                } else if (ProtectAppHelper.Companion.getInstance(getMContext()).isHidden(packageName, boolIsClone.booleanValue(), numValueOf.intValue()) || FpQLHelper.Companion.getInstance(getMContext()).isAppDisableForBlacklist(fpQLAdapterItem.getItemInfo())) {
                    String str2 = this.TAG;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
                        sbM16m2.append("onProtectListUpdate packageName " + packageName + " is protect");
                        Log.d("SystemUi--Keyguard", sbM16m2.toString());
                    }
                } else {
                    arrayList.add(fpQLAdapterItem);
                }
            } else {
                arrayList.add(fpQLAdapterItem);
            }
        }
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.$copyAdapterList = arrayList;
        VarHandle.storeStoreFence();
        companion.postOnMainThread(anonymousClass3);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws PackageManager.NameNotFoundException {
        super.onResume();
        hideLoadingLayout();
        FpQLFragmentRecycleViewAdapter mFpQLFragmentRecycleViewAdapter = getMFpQLFragmentRecycleViewAdapter();
        if (mFpQLFragmentRecycleViewAdapter == null || !mFpQLFragmentRecycleViewAdapter.isGotoInstallApp()) {
            return;
        }
        mFpQLFragmentRecycleViewAdapter.onAppInstalledCallback();
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLItemFragment
    public void setList(List<FpQLAdapterItem> list) {
        RecyclerView.RecycledViewPool recycledViewPool;
        super.setList(list);
        COUIRecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null && (recycledViewPool = mRecyclerView.getRecycledViewPool()) != null) {
            recycledViewPool.setMaxRecycledViews(1, 0);
        }
        COUIRecyclerView mRecyclerView2 = getMRecyclerView();
        if (mRecyclerView2 != null) {
            RecycleViewCacheExtension recycleViewCacheExtension = new RecycleViewCacheExtension();
            recycleViewCacheExtension.this$0 = this;
            VarHandle.storeStoreFence();
            mRecyclerView2.setViewCacheExtension(recycleViewCacheExtension);
        }
        updateRecycleAdapterData(getMAdapterList());
    }
}
