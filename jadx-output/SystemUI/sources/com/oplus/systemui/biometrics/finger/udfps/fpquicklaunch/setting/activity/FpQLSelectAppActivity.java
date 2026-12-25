package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import android.content.Intent;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.ImageView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.QuickLaunchStatistic;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.FpQLMoldelWriter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfoKey;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.ArcLayoutManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLPreviewRecycleViewAdapter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLAppInfoListFragment;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLShortcutListFragment;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper;
import com.oplus.systemui.biometrics.material.OplusBiometricMaterialManager;
import com.oplus.systemui.navigationbar.observer.NavStateObserver;
import com.oplus.systemui.statusbar.util.OplusStatusBarUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FpQLSelectAppActivity extends FpQLBaseActivity implements View.OnApplyWindowInsetsListener {
    public static final Companion Companion = new Companion();
    private static final String SCOPE_CANCEL_CAUSE = "onDestroy";
    private static final String TAG = "FpQLSelectAppActivity";
    private final ConfigurationController configurationController;
    private final ConfigurationController.ConfigurationListener configurationListener;
    public boolean isFromQuickContainer;
    private ArcLayoutManager mArcLayoutManager;
    private FpQLAppInfoListFragment mFpQLAppInfoListFragment;
    private FpQLMoldelWriter mFpQLMoldelWriter;
    private FpQLPreviewRecycleViewAdapter mFpQLPreviewItemAdapter;
    private FpQLShortcutListFragment mFpQLShortcutListFragment;
    private ImageView mFpSelectAppIcon;
    private LauncherApps mLauncherApps;
    public int mMarginTop;
    private final CopyOnWriteArrayList<ItemInfo> mMenuPreviewAppList = new CopyOnWriteArrayList<>();
    private PackageManager mPm;
    private final FpQLSelectAppActivity$mPreviewItemRemoveListener$1 mPreviewItemRemoveListener;
    public String[] mTabNames;
    private Toolbar mToolBar;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSelectAppActivity$onCreateOptionsMenu$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements MenuItem.OnMenuItemClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FpQLSelectAppActivity this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSelectAppActivity$onCreateOptionsMenu$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ FpQLSelectAppActivity this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSelectAppActivity$onCreateOptionsMenu$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C06791 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ FpQLSelectAppActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C06791(FpQLSelectAppActivity fpQLSelectAppActivity, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = fpQLSelectAppActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C06791(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C06791) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int i;
                    boolean z;
                    int i2;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    FpQLSelectAppActivity fpQLSelectAppActivity = this.this$0;
                    FpQLMoldelWriter fpQLMoldelWriter = fpQLSelectAppActivity.mFpQLMoldelWriter;
                    fpQLMoldelWriter.getClass();
                    ArrayList<ItemInfo> allItemFromProvider = fpQLMoldelWriter.getAllItemFromProvider();
                    CopyOnWriteArrayList copyOnWriteArrayList = this.this$0.mMenuPreviewAppList;
                    fpQLSelectAppActivity.getClass();
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder();
                    int size = allItemFromProvider.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ItemInfo itemInfo = allItemFromProvider.get(i3);
                        int size2 = copyOnWriteArrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                z = false;
                                i2 = 0;
                                break;
                            }
                            int i5 = i4;
                            if (Intrinsics.areEqual(itemInfo.getItemKey(), ((ItemInfo) copyOnWriteArrayList.get(i4)).getItemKey())) {
                                z = true;
                                i2 = i5;
                                break;
                            }
                            i4 = i5 + 1;
                        }
                        if (z) {
                            if (i3 != i2 && (itemInfo.getViewType() != 0 || ((ItemInfo) copyOnWriteArrayList.get(i2)).getViewType() != 0)) {
                                ItemInfoKey itemKey = itemInfo.getItemKey();
                                ItemInfoKey itemKey2 = ((ItemInfo) copyOnWriteArrayList.get(i2)).getItemKey();
                                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("{position:", i3, i2, " to ", ", content:");
                                sbM.append(itemKey);
                                sbM.append(", ");
                                sbM.append(itemKey2);
                                sbM.append("} ");
                                sb3.append(sbM.toString());
                            }
                        } else if (itemInfo.getViewType() != 0) {
                            sb2.append("{position:" + i3 + ", content:" + itemInfo.getItemKey() + "} ");
                        }
                    }
                    int size3 = copyOnWriteArrayList.size();
                    int i6 = 0;
                    while (i6 < size3) {
                        ItemInfo itemInfo2 = (ItemInfo) copyOnWriteArrayList.get(i6);
                        int size4 = allItemFromProvider.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size4) {
                                i = size3;
                                if (Intrinsics.areEqual(itemInfo2.getItemKey(), allItemFromProvider.get(i7).getItemKey())) {
                                    break;
                                }
                                i7++;
                                size3 = i;
                            } else {
                                i = size3;
                                if (itemInfo2.getViewType() != 0) {
                                    sb.append("{position:" + i6 + ", content:" + itemInfo2.getItemKey() + "} ");
                                }
                            }
                        }
                        i6++;
                        size3 = i;
                    }
                    if (sb.length() > 0 || sb2.length() > 0 || sb3.length() > 0) {
                        QuickLaunchStatistic.INSTANCE.collectDataOfSettingEdit(fpQLSelectAppActivity, sb.toString(), sb2.toString(), sb3.toString());
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList2 = this.this$0.mMenuPreviewAppList;
                    FpQLSelectAppActivity fpQLSelectAppActivity2 = this.this$0;
                    int i8 = 0;
                    for (Object obj2 : copyOnWriteArrayList2) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                            throw null;
                        }
                        ItemInfo itemInfo3 = (ItemInfo) obj2;
                        itemInfo3.setPreviewPosition(i8);
                        FpQLMoldelWriter fpQLMoldelWriter2 = fpQLSelectAppActivity2.mFpQLMoldelWriter;
                        fpQLMoldelWriter2.getClass();
                        fpQLMoldelWriter2.addOrUpdateItemToProvider(itemInfo3, i8);
                        i8 = i9;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FpQLSelectAppActivity fpQLSelectAppActivity, Continuation continuation) {
                super(2, continuation);
                this.this$0 = fpQLSelectAppActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    C06791 c06791 = new C06791(this.this$0, null);
                    this.label = 1;
                    if (BuildersKt.withContext(io2, c06791, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            switch (this.$r8$classId) {
                case 0:
                    BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), null, null, new AnonymousClass1(this.this$0, null), 3);
                    Intent intent = new Intent();
                    if (!this.this$0.isFromQuickContainer) {
                        intent.putParcelableArrayListExtra("select_item_list", new ArrayList<>(this.this$0.mMenuPreviewAppList));
                        this.this$0.setResult(3, intent);
                    }
                    this.this$0.finish();
                    FpQLHelper.Companion.getInstance(this.this$0).setChangedPreviewAppList(new ArrayList<>(this.this$0.mMenuPreviewAppList));
                    break;
                default:
                    this.this$0.finish();
                    break;
            }
            return true;
        }
    }

    public FpQLSelectAppActivity(ConfigurationController configurationController) {
        this.configurationController = configurationController;
        FpQLSelectAppActivity$configurationListener$1 fpQLSelectAppActivity$configurationListener$1 = new FpQLSelectAppActivity$configurationListener$1();
        fpQLSelectAppActivity$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = fpQLSelectAppActivity$configurationListener$1;
        FpQLSelectAppActivity$mPreviewItemRemoveListener$1 fpQLSelectAppActivity$mPreviewItemRemoveListener$1 = new FpQLSelectAppActivity$mPreviewItemRemoveListener$1();
        fpQLSelectAppActivity$mPreviewItemRemoveListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPreviewItemRemoveListener = fpQLSelectAppActivity$mPreviewItemRemoveListener$1;
    }

    public static final void access$initFpQLMenuRecycleView(FpQLSelectAppActivity fpQLSelectAppActivity) {
        RecyclerView recyclerView = (RecyclerView) fpQLSelectAppActivity.findViewById(R.id.fp_ql_menu_panel_recycle_view);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(fpQLSelectAppActivity.mArcLayoutManager);
            FpQLPreviewRecycleViewAdapter fpQLPreviewRecycleViewAdapter = fpQLSelectAppActivity.mFpQLPreviewItemAdapter;
            fpQLPreviewRecycleViewAdapter.getClass();
            fpQLPreviewRecycleViewAdapter.setItemRemoveListener(fpQLSelectAppActivity.mPreviewItemRemoveListener);
            FpQLPreviewRecycleViewAdapter fpQLPreviewRecycleViewAdapter2 = fpQLSelectAppActivity.mFpQLPreviewItemAdapter;
            fpQLPreviewRecycleViewAdapter2.getClass();
            FpQLPreviewRecycleViewAdapter.FpQLItemTouchHelperCallback callback = fpQLPreviewRecycleViewAdapter2.getCallback();
            if (callback != null) {
                new ItemTouchHelper(callback).attachToRecyclerView(recyclerView);
            }
            recyclerView.setAdapter(fpQLSelectAppActivity.mFpQLPreviewItemAdapter);
        }
    }

    public final void applyBottomNavInsets(WindowInsets windowInsets) throws Resources.NotFoundException {
        ViewGroup viewGroup;
        if (windowInsets == null) {
            View viewFindViewById = findViewById(R.id.tab_new_layout);
            windowInsets = viewFindViewById != null ? viewFindViewById.getRootWindowInsets() : null;
            if (windowInsets == null) {
                return;
            }
        }
        int i = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.card_margin_bottom);
        int navState = NavStateObserver.INSTANCE.getNavState();
        boolean z = navState == 2 || navState == 3;
        if ((z || i > 0) && (viewGroup = (ViewGroup) findViewById(android.R.id.content)) != null) {
            viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), z ? 0 : i);
            View viewFindViewById2 = findViewById(R.id.tab_new_layout);
            if (viewFindViewById2 != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams == null) {
                    return;
                }
                if (!z) {
                    dimensionPixelSize -= i;
                }
                marginLayoutParams.bottomMargin = dimensionPixelSize;
                viewFindViewById2.setLayoutParams(marginLayoutParams);
            }
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.fp_ql_push_down_exit);
    }

    public final FpQLPreviewRecycleViewAdapter getMFpQLPreviewItemAdapter() {
        return this.mFpQLPreviewItemAdapter;
    }

    public final Toolbar getMToolBar() {
        return this.mToolBar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) throws Resources.NotFoundException {
        applyBottomNavInsets(windowInsets);
        return windowInsets;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException, ClassNotFoundException {
        super.onCreate(bundle);
        OplusBiometricMaterialManager.Companion.getInstance().ensureInitialized(this);
        setContentView(R.layout.fp_ql_setting_select_app_activity);
        this.mFpSelectAppIcon = (ImageView) findViewById(R.id.fp_ql_menu_panel_fingerprint_icon);
        int i = getResources().getDisplayMetrics().densityDpi;
        this.mLauncherApps = (LauncherApps) getSystemService(LauncherApps.class);
        this.mPm = getPackageManager();
        OplusBiometricAuthControllerEx oplusBiometricAuthController = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController();
        if (oplusBiometricAuthController != null) {
            oplusBiometricAuthController.obtainFpIconForView(this, getResources(), this.mFpSelectAppIcon);
        }
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.toolbar);
        if (cOUIToolbar != null) {
            cOUIToolbar.setVisibility(0);
            cOUIToolbar.setTitle(getString(R.string.fingerprint_ql_setting_edit_title));
            cOUIToolbar.setIsTitleCenterStyle(true);
        } else {
            cOUIToolbar = null;
        }
        this.mToolBar = cOUIToolbar;
        cOUIToolbar.getClass();
        cOUIToolbar.setTitleTextColor(-16777216);
        OplusStatusBarUtils.setFpQLStatusBarTransparentAndBlackFont(this);
        getWindow().getDecorView().setBackgroundColor(getResources().getColor(R.color.fp_ql_layout_bg));
        setSupportActionBar(this.mToolBar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(false);
        }
        String[] strArr = new String[2];
        this.mTabNames = strArr;
        strArr[0] = getResources().getString(R.string.fingerprint_ql_select_shortcuts_function);
        String[] strArr2 = this.mTabNames;
        if (strArr2 == null) {
            strArr2 = null;
        }
        strArr2[1] = getResources().getString(R.string.fingerprint_ql_select_application);
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) findViewById(R.id.fpql_viewpager);
        if (cOUIViewPager2 != null) {
            cOUIViewPager2.setAdapter(new FpQLSelectAppActivity$initAppBarLayout$1(this));
        }
        View statusBarView = getStatusBarView();
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.appbar_layout);
        if (appBarLayout != null) {
            appBarLayout.addView(statusBarView, 0, statusBarView.getLayoutParams());
        }
        COUISegmentButtonLayout cOUISegmentButtonLayout = (COUISegmentButtonLayout) findViewById(R.id.segment_button);
        COUIViewPager2 cOUIViewPager22 = (COUIViewPager2) findViewById(R.id.fpql_viewpager);
        if (cOUISegmentButtonLayout != null) {
            String[] strArr3 = this.mTabNames;
            if (strArr3 == null) {
                strArr3 = null;
            }
            cOUISegmentButtonLayout.setSegmentButtons(strArr3);
        }
        if (cOUIViewPager22 != null) {
            cOUIViewPager22.setDuration(450);
            cOUIViewPager22.setInterpolator(new COUIMoveEaseInterpolator());
            cOUIViewPager22.setOffscreenPageLimit(1);
            View childAt = cOUIViewPager22.getChildAt(0);
            if (childAt != null) {
                childAt.setNestedScrollingEnabled(false);
            }
            FpQLSelectAppActivity$initViewpager$1$1 fpQLSelectAppActivity$initViewpager$1$1 = new FpQLSelectAppActivity$initViewpager$1$1();
            fpQLSelectAppActivity$initViewpager$1$1.$segmentButton = cOUISegmentButtonLayout;
            VarHandle.storeStoreFence();
            cOUIViewPager22.mExternalPageChangeCallbacks.mCallbacks.add(fpQLSelectAppActivity$initViewpager$1$1);
        }
        if (cOUISegmentButtonLayout != null) {
            FpQLSelectAppActivity$initViewpager$2 fpQLSelectAppActivity$initViewpager$2 = new FpQLSelectAppActivity$initViewpager$2();
            fpQLSelectAppActivity$initViewpager$2.$viewPager = cOUIViewPager22;
            VarHandle.storeStoreFence();
            cOUISegmentButtonLayout.setOnSelectedSegmentChangeListener(fpQLSelectAppActivity$initViewpager$2);
        }
        AppBarLayout appBarLayout2 = (AppBarLayout) findViewById(R.id.appbar_layout);
        if (appBarLayout2 != null) {
            ViewTreeObserver viewTreeObserver = appBarLayout2.getViewTreeObserver();
            FpQLSelectAppActivity$initAppBarLayout$3$1 fpQLSelectAppActivity$initAppBarLayout$3$1 = new FpQLSelectAppActivity$initAppBarLayout$3$1();
            fpQLSelectAppActivity$initAppBarLayout$3$1.$appBarLayout = appBarLayout2;
            fpQLSelectAppActivity$initAppBarLayout$3$1.this$0 = this;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnGlobalLayoutListener(fpQLSelectAppActivity$initAppBarLayout$3$1);
        }
        this.mMenuPreviewAppList.clear();
        ArrayList arrayList = new ArrayList(this.mMenuPreviewAppList);
        for (int i2 = 0; i2 < 5; i2++) {
            arrayList.add(new ItemInfo(0, i2));
        }
        this.mFpQLPreviewItemAdapter = new FpQLPreviewRecycleViewAdapter(this, this.mMenuPreviewAppList);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new FpQLSelectAppActivity$loadFpQLMenuPreviewApps$1(this, bundle, arrayList, null), 2);
        this.configurationController.addCallback(this.configurationListener);
        ViewGroup viewGroup = (ViewGroup) findViewById(android.R.id.content);
        if (viewGroup != null) {
            viewGroup.setOnApplyWindowInsetsListener(this);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.fp_ql_menu_edit, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.menu_cancel);
        if (menuItemFindItem != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            menuItemFindItem.setOnMenuItemClickListener(anonymousClass2);
        }
        MenuItem menuItemFindItem2 = menu.findItem(R.id.menu_save);
        if (menuItemFindItem2 != null) {
            AnonymousClass2 anonymousClass22 = new AnonymousClass2(0);
            anonymousClass22.this$0 = this;
            VarHandle.storeStoreFence();
            menuItemFindItem2.setOnMenuItemClickListener(anonymousClass22);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.cancel(LifecycleOwnerKt.getLifecycleScope(this), SCOPE_CANCEL_CAUSE, null);
        ProtectAppHelper.Companion companion = ProtectAppHelper.Companion;
        companion.getInstance(this).removeListener(this.mFpQLPreviewItemAdapter);
        companion.getInstance(this).removeListener(this.mFpQLShortcutListFragment);
        companion.getInstance(this).removeListener(this.mFpQLAppInfoListFragment);
        this.mFpQLShortcutListFragment = null;
        this.mFpQLAppInfoListFragment = null;
        this.configurationController.removeCallback(this.configurationListener);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        if (fragments.isEmpty()) {
            return;
        }
        if (this.mFpQLShortcutListFragment == null && fragments.size() > 0) {
            FpQLShortcutListFragment fpQLShortcutListFragment = (FpQLShortcutListFragment) fragments.get(0);
            this.mFpQLShortcutListFragment = fpQLShortcutListFragment;
            if (fpQLShortcutListFragment != null) {
                fpQLShortcutListFragment.setDisableItemList(this.mMenuPreviewAppList);
            }
        }
        if (this.mFpQLAppInfoListFragment != null || fragments.size() <= 1) {
            return;
        }
        FpQLAppInfoListFragment fpQLAppInfoListFragment = (FpQLAppInfoListFragment) fragments.get(1);
        this.mFpQLAppInfoListFragment = fpQLAppInfoListFragment;
        if (fpQLAppInfoListFragment != null) {
            fpQLAppInfoListFragment.setDisableItemList(this.mMenuPreviewAppList);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelableArrayList("select_saved_item", new ArrayList<>(this.mMenuPreviewAppList));
    }

    public final void setMFpQLPreviewItemAdapter(FpQLPreviewRecycleViewAdapter fpQLPreviewRecycleViewAdapter) {
        this.mFpQLPreviewItemAdapter = fpQLPreviewRecycleViewAdapter;
    }

    public final void setMToolBar(Toolbar toolbar) {
        this.mToolBar = toolbar;
    }
}
