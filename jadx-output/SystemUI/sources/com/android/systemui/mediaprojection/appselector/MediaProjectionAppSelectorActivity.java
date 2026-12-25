package com.android.systemui.mediaprojection.appselector;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.projection.IMediaProjection;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.app.AbstractMultiProfilePagerAdapter;
import com.android.internal.app.ChooserActivity;
import com.android.internal.app.ResolverActivity;
import com.android.internal.app.ResolverListController;
import com.android.internal.app.chooser.NotSelectableTargetInfo;
import com.android.internal.app.chooser.TargetInfo;
import com.android.internal.widget.RecyclerView;
import com.android.internal.widget.RecyclerViewAccessibilityDelegate;
import com.android.internal.widget.ResolverDrawerLayout;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.mediaprojection.MediaProjectionServiceHelper;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorComponent;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import com.android.systemui.mediaprojection.appselector.view.MediaProjectionRecentsViewController;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.AsyncActivityLauncher;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaProjectionAppSelectorActivity extends ChooserActivity implements MediaProjectionAppSelectorView, MediaProjectionAppSelectorResultHandler, LifecycleOwner {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_CAPTURE_REGION_RESULT_RECEIVER = "capture_region_result_receiver";
    public static final String EXTRA_HOST_APP_UID = "launched_from_host_uid";
    public static final String EXTRA_HOST_APP_USER_HANDLE = "launched_from_user_handle";
    public static final String EXTRA_SCREEN_SHARE_TYPE = "screen_share_type";
    public static final String KEY_CAPTURE_TARGET = "capture_region";
    public static final String NOT_SUPPORT_SYSTEMCAST_APP = "com.oplus.linker";
    public static final String TAG = "MediaProjectionAppSelectorActivity";
    private final AsyncActivityLauncher activityLauncher;
    private final ActivityManagerWrapper activityManager;
    public MediaProjectionAppSelectorComponent component;
    private final MediaProjectionAppSelectorComponent.Factory componentFactory;
    public ConfigurationController configurationController;
    public MediaProjectionAppSelectorController controller;
    private final LifecycleRegistry lifecycle;
    private final LifecycleRegistry lifecycleRegistry;
    private final Function1 listControllerFactory;
    public MediaProjectionRecentsViewController recentsViewController;
    public boolean reviewGrantedConsentRequired;
    public boolean taskSelected;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class RecyclerViewExpandingAccessibilityDelegate extends RecyclerViewAccessibilityDelegate {
        private final ResolverActivity.AppListAccessibilityDelegate delegate;

        public RecyclerViewExpandingAccessibilityDelegate(ResolverDrawerLayout resolverDrawerLayout, RecyclerView recyclerView) {
            super(recyclerView);
            this.delegate = new ResolverActivity.AppListAccessibilityDelegate(resolverDrawerLayout);
        }

        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            return this.delegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ScreenShareType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScreenShareType[] $VALUES;
        public static final ScreenShareType SystemCast;

        static {
            ScreenShareType screenShareType = new ScreenShareType("SystemCast", 0);
            SystemCast = screenShareType;
            ScreenShareType[] screenShareTypeArr = {screenShareType, new ScreenShareType(ShareToAppChipViewModel.KEY, 1), new ScreenShareType(ScreenRecordChipViewModel.KEY, 2)};
            $VALUES = screenShareTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(screenShareTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ScreenShareType valueOf(String str) {
            return (ScreenShareType) Enum.valueOf(ScreenShareType.class, str);
        }

        public static ScreenShareType[] values() {
            return (ScreenShareType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScreenShareType.values().length];
            try {
                ScreenShareType screenShareType = ScreenShareType.SystemCast;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ScreenShareType screenShareType2 = ScreenShareType.SystemCast;
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ScreenShareType screenShareType3 = ScreenShareType.SystemCast;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: $r8$lambda$GGQDZ3CrgHg-GIo4nOEAIoqk2Z4, reason: not valid java name */
    public static Unit m6121$r8$lambda$GGQDZ3CrgHgGIo4nOEAIoqk2Z4(MediaProjectionAppSelectorActivity mediaProjectionAppSelectorActivity, ActivityOptions.LaunchCookie launchCookie) {
        mediaProjectionAppSelectorActivity.returnSelectedApp(launchCookie, mediaProjectionAppSelectorActivity.activityManager.getRunningTask().taskId);
        return Unit.INSTANCE;
    }

    public MediaProjectionAppSelectorActivity(MediaProjectionAppSelectorComponent.Factory factory, AsyncActivityLauncher asyncActivityLauncher, ActivityManagerWrapper activityManagerWrapper, @VisibleForTesting Function1 function1) {
        this.componentFactory = factory;
        this.activityLauncher = asyncActivityLauncher;
        this.activityManager = activityManagerWrapper;
        this.listControllerFactory = function1;
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.lifecycleRegistry = lifecycleRegistry;
        this.lifecycle = lifecycleRegistry;
    }

    private final int getHostUid() {
        if (getIntent().hasExtra("launched_from_host_uid")) {
            return getIntent().getIntExtra("launched_from_host_uid", -1);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("MediaProjectionAppSelectorActivity should be provided with launched_from_host_uid extra");
        return 0;
    }

    private final UserHandle getHostUserHandle() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("MediaProjectionAppSelectorActivity should be launched with extras");
            return null;
        }
        UserHandle userHandle = (UserHandle) extras.getParcelable("launched_from_user_handle");
        if (userHandle != null) {
            return userHandle;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("MediaProjectionAppSelectorActivity should be provided with launched_from_user_handle extra");
        return null;
    }

    private final int getIconResId() {
        ScreenShareType screenShareType = getScreenShareType();
        int i = screenShareType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[screenShareType.ordinal()];
        if (i == -1 || i == 1) {
            return R.drawable.ic_present_to_all;
        }
        if (i == 2) {
            return R.drawable.ic_cast_connected;
        }
        if (i == 3) {
            return R.drawable.ic_screenrecord;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    private final Integer getIconTintResId() {
        ScreenShareType screenShareType = getScreenShareType();
        if ((screenShareType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[screenShareType.ordinal()]) == 3) {
            return Integer.valueOf(R.color.screenrecord_icon_color);
        }
        return null;
    }

    private final ScreenShareType getScreenShareType() {
        String stringExtra;
        if (!getIntent().hasExtra(EXTRA_SCREEN_SHARE_TYPE) || (stringExtra = getIntent().getStringExtra(EXTRA_SCREEN_SHARE_TYPE)) == null) {
            return null;
        }
        try {
            return ScreenShareType.valueOf(stringExtra);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    private final int getTitleResId() {
        ScreenShareType screenShareType = getScreenShareType();
        int i = screenShareType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[screenShareType.ordinal()];
        if (i == -1) {
            return R.string.screen_share_generic_app_selector_title;
        }
        if (i == 1) {
            return R.string.media_projection_entry_share_app_selector_title;
        }
        if (i == 2) {
            return R.string.media_projection_entry_cast_app_selector_title;
        }
        if (i == 3) {
            return R.string.screenrecord_app_selector_title;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    public final int appliedThemeResId() {
        return R.style.Theme_SystemUI_MediaProjectionAppSelector;
    }

    @Override // com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorView
    public void bind(List<RecentTask> list) {
        String packageName;
        if (getScreenShareType() == ScreenShareType.SystemCast) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                RecentTask recentTask = (RecentTask) obj;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    StringBuilder sb = new StringBuilder("MediaProjectionAppSelectorActivity-->");
                    ComponentName baseIntentComponent = recentTask.getBaseIntentComponent();
                    String packageName2 = baseIntentComponent != null ? baseIntentComponent.getPackageName() : null;
                    ComponentName topActivityComponent = recentTask.getTopActivityComponent();
                    sb.append("[excludePackage] base = " + packageName2 + ", top = " + (topActivityComponent != null ? topActivityComponent.getPackageName() : null));
                    Log.d("SystemUi--Common", sb.toString());
                }
                ComponentName baseIntentComponent2 = recentTask.getBaseIntentComponent();
                if (baseIntentComponent2 == null || (packageName = baseIntentComponent2.getPackageName()) == null) {
                    ComponentName topActivityComponent2 = recentTask.getTopActivityComponent();
                    packageName = topActivityComponent2 != null ? topActivityComponent2.getPackageName() : null;
                }
                if (!Intrinsics.areEqual(packageName, NOT_SUPPORT_SYSTEMCAST_APP)) {
                    arrayList.add(obj);
                }
            }
            MediaProjectionRecentsViewController mediaProjectionRecentsViewController = this.recentsViewController;
            (mediaProjectionRecentsViewController != null ? mediaProjectionRecentsViewController : null).bind(arrayList);
        } else {
            MediaProjectionRecentsViewController mediaProjectionRecentsViewController2 = this.recentsViewController;
            (mediaProjectionRecentsViewController2 != null ? mediaProjectionRecentsViewController2 : null).bind(list);
        }
        if (((ChooserActivity) this).mMultiProfilePagerAdapter.getCount() > 1) {
            return;
        }
        ((ChooserActivity) this).mMultiProfilePagerAdapter.getPersonalListAdapter().notifyDataSetChanged();
    }

    public AbstractMultiProfilePagerAdapter.EmptyStateProvider createBlockerEmptyStateProvider() {
        MediaProjectionAppSelectorComponent mediaProjectionAppSelectorComponent = this.component;
        if (mediaProjectionAppSelectorComponent == null) {
            mediaProjectionAppSelectorComponent = null;
        }
        return mediaProjectionAppSelectorComponent.getEmptyStateProvider();
    }

    public ViewGroup createContentPreviewView(ViewGroup viewGroup) {
        MediaProjectionRecentsViewController mediaProjectionRecentsViewController = this.recentsViewController;
        if (mediaProjectionRecentsViewController == null) {
            mediaProjectionRecentsViewController = null;
        }
        return mediaProjectionRecentsViewController.createView(viewGroup);
    }

    public ResolverListController createListController(UserHandle userHandle) {
        ResolverListController resolverListController;
        Function1 function1 = this.listControllerFactory;
        return (function1 == null || (resolverListController = (ResolverListController) function1.invoke(userHandle)) == null) ? super.createListController(userHandle) : resolverListController;
    }

    public AbstractMultiProfilePagerAdapter.MyUserIdProvider createMyUserIdProvider() {
        return new AbstractMultiProfilePagerAdapter.MyUserIdProvider() { // from class: com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorActivity.createMyUserIdProvider.1
            public int getMyUserId() {
                MediaProjectionAppSelectorComponent mediaProjectionAppSelectorComponent = MediaProjectionAppSelectorActivity.this.component;
                if (mediaProjectionAppSelectorComponent == null) {
                    mediaProjectionAppSelectorComponent = null;
                }
                return mediaProjectionAppSelectorComponent.getHostUserHandle().getIdentifier();
            }
        };
    }

    public int getLayoutResource() {
        return R.layout.media_projection_app_selector;
    }

    public void onActivityStarted(TargetInfo targetInfo) {
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ConfigurationController configurationController = this.configurationController;
        if (configurationController == null) {
            configurationController = null;
        }
        configurationController.onConfigurationChanged(configuration);
    }

    public void onCreate(Bundle bundle) {
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        MediaProjectionAppSelectorComponent mediaProjectionAppSelectorComponentCreate = this.componentFactory.create(getHostUserHandle(), getHostUid(), getCallingPackage(), this, this, bundle == null);
        this.component = mediaProjectionAppSelectorComponentCreate;
        if (mediaProjectionAppSelectorComponentCreate == null) {
            mediaProjectionAppSelectorComponentCreate = null;
        }
        Iterator<T> it = mediaProjectionAppSelectorComponentCreate.getLifecycleObservers().iterator();
        while (it.hasNext()) {
            getLifecycle().addObserver((DefaultLifecycleObserver) it.next());
        }
        MediaProjectionAppSelectorComponent mediaProjectionAppSelectorComponent = this.component;
        if (mediaProjectionAppSelectorComponent == null) {
            mediaProjectionAppSelectorComponent = null;
        }
        this.configurationController = mediaProjectionAppSelectorComponent.getConfigurationController();
        MediaProjectionAppSelectorComponent mediaProjectionAppSelectorComponent2 = this.component;
        if (mediaProjectionAppSelectorComponent2 == null) {
            mediaProjectionAppSelectorComponent2 = null;
        }
        this.controller = mediaProjectionAppSelectorComponent2.getController();
        MediaProjectionAppSelectorComponent mediaProjectionAppSelectorComponent3 = this.component;
        if (mediaProjectionAppSelectorComponent3 == null) {
            mediaProjectionAppSelectorComponent3 = null;
        }
        this.recentsViewController = mediaProjectionAppSelectorComponent3.getRecentsViewController();
        Intent intent = getIntent();
        Resources resources = getResources();
        MediaProjectionAppSelectorComponent mediaProjectionAppSelectorComponent4 = this.component;
        if (mediaProjectionAppSelectorComponent4 == null) {
            mediaProjectionAppSelectorComponent4 = null;
        }
        UserHandle hostUserHandle = mediaProjectionAppSelectorComponent4.getHostUserHandle();
        MediaProjectionAppSelectorComponent mediaProjectionAppSelectorComponent5 = this.component;
        if (mediaProjectionAppSelectorComponent5 == null) {
            mediaProjectionAppSelectorComponent5 = null;
        }
        UserHandle personalProfileUserHandle = mediaProjectionAppSelectorComponent5.getPersonalProfileUserHandle();
        Intent intent2 = new Intent("android.intent.action.MAIN");
        intent2.addCategory("android.intent.category.LAUNCHER");
        intent.putExtra("android.intent.extra.INTENT", intent2);
        intent.putExtra("android.intent.extra.TITLE", resources.getString(getTitleResId()));
        intent.putExtra("com.android.internal.app.ResolverActivity.EXTRA_SELECTED_PROFILE", 1 ^ (Intrinsics.areEqual(hostUserHandle, personalProfileUserHandle) ? 1 : 0));
        this.reviewGrantedConsentRequired = getIntent().getBooleanExtra("extra_media_projection_user_consent_required", false);
        super.onCreate(bundle);
        MediaProjectionAppSelectorController mediaProjectionAppSelectorController = this.controller;
        if (mediaProjectionAppSelectorController == null) {
            mediaProjectionAppSelectorController = null;
        }
        mediaProjectionAppSelectorController.init();
        ImageView imageView = (ImageView) findViewById(R.id.media_projection_app_selector_icon);
        if (imageView != null) {
            imageView.setImageResource(getIconResId());
            Integer iconTintResId = getIconTintResId();
            if (iconTintResId != null) {
                imageView.setColorFilter(getResources().getColor(iconTintResId.intValue(), getTheme()));
            }
        }
        ResolverDrawerLayout resolverDrawerLayoutFindViewById = findViewById(android.R.id.expand_activities_button);
        if (resolverDrawerLayoutFindViewById == null) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, "[ResolverDrawerLayout] view is null", null, 8);
            return;
        }
        int count = ((ChooserActivity) this).mMultiProfilePagerAdapter.getCount();
        for (int i = 0; i < count; i++) {
            RecyclerView recyclerViewFindViewById = ((ChooserActivity) this).mMultiProfilePagerAdapter.getItem(i).rootView.findViewById(android.R.id.splashscreen);
            if (recyclerViewFindViewById == null || !(recyclerViewFindViewById instanceof RecyclerView)) {
                Log.wtf(TAG, "MediaProjection only supports RecyclerView");
            } else {
                RecyclerView recyclerView = recyclerViewFindViewById;
                recyclerView.setAccessibilityDelegate(new RecyclerViewExpandingAccessibilityDelegate(resolverDrawerLayoutFindViewById, recyclerView));
            }
        }
    }

    public final void onDestroy() {
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        MediaProjectionAppSelectorComponent mediaProjectionAppSelectorComponent = this.component;
        if (mediaProjectionAppSelectorComponent == null) {
            mediaProjectionAppSelectorComponent = null;
        }
        Iterator<T> it = mediaProjectionAppSelectorComponent.getLifecycleObservers().iterator();
        while (it.hasNext()) {
            getLifecycle().removeObserver((DefaultLifecycleObserver) it.next());
        }
        if (!this.taskSelected) {
            MediaProjectionServiceHelper.Companion.setReviewedConsentIfNeeded(0, this.reviewGrantedConsentRequired, null);
            if (isFinishing()) {
                MediaProjectionAppSelectorController mediaProjectionAppSelectorController = this.controller;
                if (mediaProjectionAppSelectorController == null) {
                    mediaProjectionAppSelectorController = null;
                }
                mediaProjectionAppSelectorController.onSelectorDismissed();
            }
        }
        this.activityLauncher.destroy();
        MediaProjectionAppSelectorController mediaProjectionAppSelectorController2 = this.controller;
        (mediaProjectionAppSelectorController2 != null ? mediaProjectionAppSelectorController2 : null).destroy();
        super.onDestroy();
    }

    public final void onPause() {
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        super.onPause();
    }

    public final void onResume() {
        super.onResume();
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    public final void onStart() {
        super.onStart();
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    public final void onStop() {
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        super.onStop();
    }

    @Override // com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorResultHandler
    public void returnSelectedApp(ActivityOptions.LaunchCookie launchCookie, int i) {
        this.taskSelected = true;
        if (getIntent().hasExtra(EXTRA_CAPTURE_REGION_RESULT_RECEIVER)) {
            ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra(EXTRA_CAPTURE_REGION_RESULT_RECEIVER, ResultReceiver.class);
            MediaProjectionCaptureTarget mediaProjectionCaptureTarget = new MediaProjectionCaptureTarget(launchCookie, i);
            Bundle bundle = new Bundle();
            bundle.putParcelable(KEY_CAPTURE_TARGET, mediaProjectionCaptureTarget);
            resultReceiver.send(-1, bundle);
        } else {
            IMediaProjection iMediaProjectionAsInterface = IMediaProjection.Stub.asInterface(getIntent().getIBinderExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION"));
            iMediaProjectionAsInterface.setLaunchCookie(launchCookie);
            iMediaProjectionAsInterface.setTaskId(i);
            Intent intent = new Intent();
            intent.putExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION", iMediaProjectionAsInterface.asBinder());
            setResult(-1, intent);
            setForceSendResultForMediaProjection();
            MediaProjectionServiceHelper.Companion.setReviewedConsentIfNeeded(2, this.reviewGrantedConsentRequired, iMediaProjectionAsInterface);
        }
        finish();
    }

    public final boolean shouldGetOnlyDefaultActivities() {
        return false;
    }

    public final boolean shouldShowContentPreview() {
        if (((ChooserActivity) this).mMultiProfilePagerAdapter.getCount() > 1) {
            return true;
        }
        MediaProjectionRecentsViewController mediaProjectionRecentsViewController = this.recentsViewController;
        if (mediaProjectionRecentsViewController == null) {
            mediaProjectionRecentsViewController = null;
        }
        return mediaProjectionRecentsViewController.getHasRecentTasks();
    }

    public final boolean shouldShowServiceTargets() {
        return false;
    }

    public final boolean shouldShowStickyContentPreviewWhenEmpty() {
        return shouldShowContentPreview();
    }

    public final void startSelected(int i, boolean z, boolean z2) {
        TargetInfo targetInfoTargetInfoForPosition = ((ChooserActivity) this).mChooserMultiProfilePagerAdapter.getActiveListAdapter().targetInfoForPosition(i, z2);
        if (targetInfoTargetInfoForPosition == null || (targetInfoTargetInfoForPosition instanceof NotSelectableTargetInfo)) {
            return;
        }
        Intent intent = new Intent(targetInfoTargetInfoForPosition.getResolvedIntent());
        intent.setFlags(intent.getFlags() | 268435456);
        intent.setFlags(intent.getFlags() & (-33554433));
        ActivityOptions.LaunchCookie launchCookie = new ActivityOptions.LaunchCookie("media_projection_launch_token");
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchCookie(launchCookie);
        activityOptionsMakeBasic.setLaunchDisplayId(getDisplayId());
        UserHandle userHandle = ((ChooserActivity) this).mMultiProfilePagerAdapter.getActiveListAdapter().getUserHandle();
        AsyncActivityLauncher asyncActivityLauncher = this.activityLauncher;
        userHandle.getClass();
        Bundle bundle = activityOptionsMakeBasic.toBundle();
        MediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0 mediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0 = new MediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0();
        mediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0.f$0 = this;
        mediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0.f$1 = launchCookie;
        VarHandle.storeStoreFence();
        asyncActivityLauncher.startActivityAsUser(intent, userHandle, bundle, mediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0);
        targetInfoTargetInfoForPosition.isSuspended();
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public LifecycleRegistry getLifecycle() {
        return this.lifecycle;
    }

    public MediaProjectionAppSelectorActivity(MediaProjectionAppSelectorComponent.Factory factory, AsyncActivityLauncher asyncActivityLauncher, ActivityManagerWrapper activityManagerWrapper) {
        this(factory, asyncActivityLauncher, activityManagerWrapper, null);
    }
}
