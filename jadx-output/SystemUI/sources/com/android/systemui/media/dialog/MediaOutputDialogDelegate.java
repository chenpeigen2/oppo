package com.android.systemui.media.dialog;

import android.R;
import android.app.Dialog;
import android.app.WallpaperColors;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.broadcast.BroadcastSender$$ExternalSyntheticLambda0;
import com.android.systemui.media.dialog.MediaSwitchingController;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.google.android.material.button.MaterialButton;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputDialogDelegate implements SystemUIDialog.Delegate, MediaSwitchingController.Callback {
    private static final String ABOVE_STATUS_BAR = "above_status_bar";
    public static final Companion Companion = new Companion();
    private static final String INCLUDE_PLAYBACK_AND_APP_METADATA = "include_playback_and_app_metadata";
    private static final String TAG = "MediaOutputDialog";
    private static final String USE_SYSTEM_COLORS = "use_system_colors";
    public final boolean aboveStatusBar;
    private final Context context;
    private SystemUIDialog currentDialog;
    public MediaOutputAdapter mAdapter;
    public ImageView mAppResourceIconNormal;
    public ImageView mAppResourceIconSmall;
    public MaterialButton mAudioSharingButton;
    private final BroadcastSender mBroadcastSender;
    public MaterialButton mConnectDeviceButton;
    public Context mContext;
    public ViewGroup mDeviceListLayout;
    public RecyclerView mDevicesRecyclerView;
    public ViewGroup mDialogFooter;
    public View mDialogView;
    public boolean mDismissing;
    public Button mDoneButton;
    public ImageView mHeaderIcon;
    public TextView mHeaderSubtitle;
    public TextView mHeaderTitle;
    public final boolean mIncludePlaybackAndAppMetadata;
    public LayoutManagerWrapper mLayoutManager;
    private final Handler mMainThreadHandler = new Handler(Looper.getMainLooper());
    public LinearLayout mMediaMetadataSectionLayout;
    private final MediaSwitchingController mMediaSwitchingController;
    private final OnDialogEventListener mOnDialogEventListener;
    public ViewGroup mQuickAccessShelf;
    public Button mStopButton;
    private final UiEventLogger mUiEventLogger;
    public final boolean mUseSystemColors;
    public Button mWarningFixButton;
    public ViewGroup mWarningSection;
    public TextView mWarningTextView;
    private final SystemUIDialog.Factory systemUIDialogFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        MediaOutputDialogDelegate create(boolean z, MediaSwitchingController mediaSwitchingController, boolean z2, OnDialogEventListener onDialogEventListener, boolean z3);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LayoutManagerWrapper extends LinearLayoutManager {
        public LayoutManagerWrapper(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            MediaOutputDialogDelegate mediaOutputDialogDelegate = MediaOutputDialogDelegate.this;
            mediaOutputDialogDelegate.mMediaSwitchingController.setRefreshing(false);
            mediaOutputDialogDelegate.mMediaSwitchingController.refreshDataSetIfNeeded();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaOutputEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MediaOutputEvent[] $VALUES;
        public static final MediaOutputEvent MEDIA_OUTPUT_DIALOG_SHOW;
        private final int mId = 655;

        static {
            MediaOutputEvent mediaOutputEvent = new MediaOutputEvent();
            MEDIA_OUTPUT_DIALOG_SHOW = mediaOutputEvent;
            MediaOutputEvent[] mediaOutputEventArr = {mediaOutputEvent};
            $VALUES = mediaOutputEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mediaOutputEventArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static MediaOutputEvent valueOf(String str) {
            return (MediaOutputEvent) Enum.valueOf(MediaOutputEvent.class, str);
        }

        public static MediaOutputEvent[] values() {
            return (MediaOutputEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.mId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnDialogEventListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.dialog.MediaOutputDialogDelegate$onCreate$4, reason: invalid class name */
    public final class AnonymousClass4 extends RecyclerView.OnScrollListener {
        public /* synthetic */ MediaOutputDialogDelegate this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            MediaOutputDialogDelegate.access$changeFooterColorForScroll(this.this$0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.dialog.MediaOutputDialogDelegate$onCreate$5, reason: invalid class name */
    public final class AnonymousClass5 implements View.OnLayoutChangeListener {
        public /* synthetic */ MediaOutputDialogDelegate this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            MediaOutputDialogDelegate.access$changeFooterColorForScroll(this.this$0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.dialog.MediaOutputDialogDelegate$onMediaChanged$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MediaOutputDialogDelegate this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.refresh();
                    break;
                case 1:
                    this.this$0.updateAppResourceIcon();
                    MediaOutputDialogDelegate mediaOutputDialogDelegate = this.this$0;
                    LinearLayout linearLayout = mediaOutputDialogDelegate.mMediaMetadataSectionLayout;
                    if (linearLayout == null) {
                        linearLayout = null;
                    }
                    linearLayout.setVisibility(mediaOutputDialogDelegate.isSmallScreenHeight() ? 8 : 0);
                    break;
                case 2:
                    this.this$0.refresh(true);
                    break;
                case 3:
                    this.this$0.refreshQuickAccessShelf();
                    break;
                default:
                    this.this$0.refresh();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.dialog.MediaOutputDialogDelegate$refresh$1, reason: invalid class name and case insensitive filesystem */
    public final class ViewOnClickListenerC14561 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ ViewOnClickListenerC14561(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    ((MediaOutputDialogDelegate) this.this$0).onStopButtonClick();
                    break;
                case 1:
                    ((MediaOutputDialogDelegate) this.this$0).onStopButtonClick();
                    break;
                case 2:
                    ((MediaOutputDialogDelegate) this.this$0).mMediaSwitchingController.tryToLaunchMediaApplication(view);
                    break;
                case 3:
                    ((MediaOutputDialogDelegate) this.this$0).mMediaSwitchingController.launchAudioSharing(view);
                    break;
                case 4:
                    ((MediaOutputDialogDelegate) this.this$0).mMediaSwitchingController.launchBluetoothPairing(view);
                    break;
                case 5:
                    ((MediaOutputDialogDelegate) this.this$0).mMediaSwitchingController.tryToLaunchMissingPermissionsResolveIntent();
                    break;
                default:
                    ((SystemUIDialog) this.this$0).dismiss();
                    break;
            }
        }
    }

    public MediaOutputDialogDelegate(boolean z, MediaSwitchingController mediaSwitchingController, boolean z2, OnDialogEventListener onDialogEventListener, boolean z3, Context context, BroadcastSender broadcastSender, UiEventLogger uiEventLogger, SystemUIDialog.Factory factory) {
        this.aboveStatusBar = z;
        this.mMediaSwitchingController = mediaSwitchingController;
        this.mIncludePlaybackAndAppMetadata = z2;
        this.mUseSystemColors = z3;
        this.context = context;
        this.mBroadcastSender = broadcastSender;
        this.mUiEventLogger = uiEventLogger;
        this.systemUIDialogFactory = factory;
        this.mAdapter = new MediaOutputAdapter(mediaSwitchingController);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$changeFooterColorForScroll(com.android.systemui.media.dialog.MediaOutputDialogDelegate r4) {
        /*
            com.android.systemui.media.dialog.MediaOutputDialogDelegate$LayoutManagerWrapper r0 = r4.mLayoutManager
            r1 = 0
            if (r0 != 0) goto L6
            r0 = r1
        L6:
            int r0 = r0.getItemCount()
            com.android.systemui.media.dialog.MediaOutputDialogDelegate$LayoutManagerWrapper r2 = r4.mLayoutManager
            if (r2 != 0) goto Lf
            r2 = r1
        Lf:
            int r2 = r2.findLastCompletelyVisibleItemPosition()
            if (r0 <= 0) goto L1a
            r3 = 1
            int r0 = r0 - r3
            if (r2 == r0) goto L1a
            goto L1b
        L1a:
            r3 = 0
        L1b:
            com.android.systemui.media.dialog.MediaSwitchingController r0 = r4.mMediaSwitchingController
            com.android.systemui.media.dialog.MediaOutputColorScheme r0 = r0.getColorScheme()
            android.view.ViewGroup r4 = r4.mDialogFooter
            if (r4 != 0) goto L26
            goto L27
        L26:
            r1 = r4
        L27:
            android.graphics.drawable.Drawable r4 = r1.getBackground()
            if (r4 == 0) goto L3b
            if (r3 == 0) goto L34
            int r0 = r0.getSurfaceContainerHigh()
            goto L38
        L34:
            int r0 = r0.getSurfaceContainer()
        L38:
            r4.setTint(r0)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.dialog.MediaOutputDialogDelegate.access$changeFooterColorForScroll(com.android.systemui.media.dialog.MediaOutputDialogDelegate):void");
    }

    public static ColorStateList getButtonColorStateList(int i, int i2) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_activated}, new int[0]}, new int[]{i2, i});
    }

    public static /* synthetic */ void getMAdapter$annotations() {
    }

    public static /* synthetic */ void getMDialogView$annotations() {
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        Window window;
        SystemUIDialog systemUIDialogCreate = this.systemUIDialogFactory.create(this, this.context, com.android.systemui.R.style.Theme_SystemUI_Dialog_Media, true, true);
        if (!this.aboveStatusBar && (window = systemUIDialogCreate.getWindow()) != null) {
            window.setType(2038);
        }
        this.currentDialog = systemUIDialogCreate;
        return systemUIDialogCreate;
    }

    public final void dismiss() {
        SystemUIDialog systemUIDialog = this.currentDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
        }
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void dismissDialog() {
        SystemUIDialog systemUIDialog = this.currentDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
        }
        BroadcastSender broadcastSender = this.mBroadcastSender;
        broadcastSender.getClass();
        BroadcastSender$$ExternalSyntheticLambda0 broadcastSender$$ExternalSyntheticLambda0 = new BroadcastSender$$ExternalSyntheticLambda0();
        broadcastSender$$ExternalSyntheticLambda0.f$0 = broadcastSender;
        VarHandle.storeStoreFence();
        broadcastSender.sendInBackground("closeSystemDialogs", broadcastSender$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    public final View getMDialogView() {
        View view = this.mDialogView;
        if (view != null) {
            return view;
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    public final boolean isSmallScreenHeight() {
        Context context = this.mContext;
        if (context == null) {
            context = null;
        }
        return context.getResources().getConfiguration().screenHeightDp <= 400;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onConfigurationChanged(SystemUIDialog systemUIDialog, Configuration configuration) {
        Handler handler = this.mMainThreadHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        Context context = systemUIDialog.getContext();
        this.mContext = context;
        if (context == null) {
            context = null;
        }
        setMDialogView(LayoutInflater.from(context).inflate(com.android.systemui.R.layout.media_output_dialog, (ViewGroup) null));
        Window window = systemUIDialog.getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.gravity = 17;
        }
        if (attributes != null) {
            attributes.setFitInsetsTypes(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
        }
        if (attributes != null) {
            attributes.setFitInsetsSides(WindowInsets.Side.all());
        }
        int i = 1;
        if (attributes != null) {
            attributes.setFitInsetsIgnoringVisibility(true);
        }
        Window window2 = systemUIDialog.getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        Window window3 = systemUIDialog.getWindow();
        if (window3 != null) {
            window3.setContentView(getMDialogView());
        }
        Window window4 = systemUIDialog.getWindow();
        if (window4 != null) {
            Context context2 = this.mContext;
            if (context2 == null) {
                context2 = null;
            }
            window4.setTitle(context2.getString(com.android.systemui.R.string.media_output_dialog_accessibility_title));
        }
        Window window5 = systemUIDialog.getWindow();
        if (window5 != null) {
            window5.setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        }
        Context context3 = this.mContext;
        if (context3 == null) {
            context3 = null;
        }
        this.mLayoutManager = new LayoutManagerWrapper(context3);
        this.mHeaderTitle = (TextView) getMDialogView().requireViewById(com.android.systemui.R.id.header_title);
        this.mHeaderSubtitle = (TextView) getMDialogView().requireViewById(com.android.systemui.R.id.header_subtitle);
        this.mHeaderIcon = (ImageView) getMDialogView().requireViewById(com.android.systemui.R.id.header_icon);
        this.mAppResourceIconNormal = (ImageView) getMDialogView().requireViewById(com.android.systemui.R.id.app_source_icon);
        this.mAppResourceIconSmall = (ImageView) getMDialogView().requireViewById(com.android.systemui.R.id.app_source_icon_small_screen_height);
        this.mQuickAccessShelf = (ViewGroup) getMDialogView().requireViewById(com.android.systemui.R.id.quick_access_shelf);
        this.mConnectDeviceButton = (MaterialButton) getMDialogView().requireViewById(com.android.systemui.R.id.connect_device);
        this.mAudioSharingButton = (MaterialButton) getMDialogView().requireViewById(com.android.systemui.R.id.audio_sharing);
        this.mDevicesRecyclerView = (RecyclerView) getMDialogView().requireViewById(com.android.systemui.R.id.list_result);
        this.mDialogFooter = (ViewGroup) getMDialogView().requireViewById(com.android.systemui.R.id.dialog_footer);
        this.mMediaMetadataSectionLayout = (LinearLayout) getMDialogView().requireViewById(com.android.systemui.R.id.media_metadata_section);
        this.mDeviceListLayout = (ViewGroup) getMDialogView().requireViewById(com.android.systemui.R.id.device_list);
        this.mDoneButton = (Button) getMDialogView().requireViewById(com.android.systemui.R.id.done);
        this.mStopButton = (Button) getMDialogView().requireViewById(com.android.systemui.R.id.stop);
        this.mWarningSection = (ViewGroup) getMDialogView().requireViewById(com.android.systemui.R.id.warning_section);
        this.mWarningTextView = (TextView) getMDialogView().requireViewById(com.android.systemui.R.id.warning_text);
        this.mWarningFixButton = (Button) getMDialogView().requireViewById(com.android.systemui.R.id.warning_fix_button);
        updateAppResourceIcon();
        LinearLayout linearLayout = this.mMediaMetadataSectionLayout;
        if (linearLayout == null) {
            linearLayout = null;
        }
        linearLayout.setVisibility(isSmallScreenHeight() ? 8 : 0);
        LayoutManagerWrapper layoutManagerWrapper = this.mLayoutManager;
        if (layoutManagerWrapper == null) {
            layoutManagerWrapper = null;
        }
        layoutManagerWrapper.setAutoMeasureEnabled(true);
        RecyclerView recyclerView = this.mDevicesRecyclerView;
        if (recyclerView == null) {
            recyclerView = null;
        }
        LayoutManagerWrapper layoutManagerWrapper2 = this.mLayoutManager;
        if (layoutManagerWrapper2 == null) {
            layoutManagerWrapper2 = null;
        }
        recyclerView.setLayoutManager(layoutManagerWrapper2);
        RecyclerView recyclerView2 = this.mDevicesRecyclerView;
        if (recyclerView2 == null) {
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(this.mAdapter);
        RecyclerView recyclerView3 = this.mDevicesRecyclerView;
        if (recyclerView3 == null) {
            recyclerView3 = null;
        }
        recyclerView3.setHasFixedSize(false);
        Button button = this.mDoneButton;
        if (button == null) {
            button = null;
        }
        ViewOnClickListenerC14561 viewOnClickListenerC14561 = new ViewOnClickListenerC14561(6);
        viewOnClickListenerC14561.this$0 = systemUIDialog;
        VarHandle.storeStoreFence();
        button.setOnClickListener(viewOnClickListenerC14561);
        Button button2 = this.mStopButton;
        if (button2 == null) {
            button2 = null;
        }
        ViewOnClickListenerC14561 viewOnClickListenerC145612 = new ViewOnClickListenerC14561(i);
        viewOnClickListenerC145612.this$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(viewOnClickListenerC145612);
        if (this.mMediaSwitchingController.getAppLaunchIntent() != null) {
            LinearLayout linearLayout2 = this.mMediaMetadataSectionLayout;
            if (linearLayout2 == null) {
                linearLayout2 = null;
            }
            ViewOnClickListenerC14561 viewOnClickListenerC145613 = new ViewOnClickListenerC14561(2);
            viewOnClickListenerC145613.this$0 = this;
            VarHandle.storeStoreFence();
            linearLayout2.setOnClickListener(viewOnClickListenerC145613);
        }
        this.mDismissing = false;
        RecyclerView recyclerView4 = this.mDevicesRecyclerView;
        if (recyclerView4 == null) {
            recyclerView4 = null;
        }
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        recyclerView4.addOnScrollListener(anonymousClass4);
        RecyclerView recyclerView5 = this.mDevicesRecyclerView;
        ViewGroup viewGroup = recyclerView5 != null ? recyclerView5 : null;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.addOnLayoutChangeListener(anonymousClass5);
        this.mUiEventLogger.log(MediaOutputEvent.MEDIA_OUTPUT_DIALOG_SHOW);
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onDeviceListChanged() {
        Handler handler = this.mMainThreadHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onMediaChanged() {
        Handler handler = this.mMainThreadHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onMediaStoppedOrPaused() {
        SystemUIDialog systemUIDialog;
        SystemUIDialog systemUIDialog2 = this.currentDialog;
        if (systemUIDialog2 == null || !systemUIDialog2.isShowing() || (systemUIDialog = this.currentDialog) == null) {
            return;
        }
        systemUIDialog.dismiss();
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onQuickAccessButtonsChanged() {
        Handler handler = this.mMainThreadHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(3);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onRouteChanged() {
        Handler handler = this.mMainThreadHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(4);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onStop(SystemUIDialog systemUIDialog) {
        this.mMediaSwitchingController.stop();
        this.currentDialog = null;
    }

    public final void onStopButtonClick() {
        this.mMediaSwitchingController.releaseSession();
        SystemUIDialog systemUIDialog = this.currentDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismissWithoutAnimation();
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void refresh(boolean z) {
        if (this.mDismissing || this.mMediaSwitchingController.isRefreshing()) {
            return;
        }
        this.mMediaSwitchingController.setRefreshing(true);
        IconCompat headerIcon = this.mMediaSwitchingController.getHeaderIcon();
        int i = 5;
        int i2 = 0;
        if (headerIcon != null) {
            Icon icon$1 = headerIcon.toIcon$1();
            if (!(icon$1.getType() == 1 || icon$1.getType() == 5) == true || this.mUseSystemColors) {
                updateButtonBackgroundColorFilter();
                updateDialogBackgroundColor();
            } else {
                Context context = this.mContext;
                if (context == null) {
                    context = null;
                }
                this.mMediaSwitchingController.updateCurrentColorScheme(WallpaperColors.fromBitmap(icon$1.getBitmap()), (context.getResources().getConfiguration().uiMode & 48) == 32);
                updateButtonBackgroundColorFilter();
                updateDialogBackgroundColor();
            }
            ImageView imageView = this.mHeaderIcon;
            if (imageView == null) {
                imageView = null;
            }
            imageView.setVisibility(0);
            ImageView imageView2 = this.mHeaderIcon;
            if (imageView2 == null) {
                imageView2 = null;
            }
            imageView2.setImageIcon(icon$1);
        } else {
            updateButtonBackgroundColorFilter();
            updateDialogBackgroundColor();
            ImageView imageView3 = this.mHeaderIcon;
            if (imageView3 == null) {
                imageView3 = null;
            }
            imageView3.setVisibility(8);
        }
        updateAppResourceIcon();
        TextView textView = this.mHeaderTitle;
        if (this.mIncludePlaybackAndAppMetadata) {
            if (textView == null) {
                textView = null;
            }
            textView.setText(this.mMediaSwitchingController.getHeaderTitle());
            TextView textView2 = this.mHeaderTitle;
            if (textView2 == null) {
                textView2 = null;
            }
            textView2.setTextColor(this.mMediaSwitchingController.getColorScheme().getOnSurface());
            CharSequence headerSubTitle = this.mMediaSwitchingController.getHeaderSubTitle();
            if (headerSubTitle == null || headerSubTitle.length() == 0) {
                TextView textView3 = this.mHeaderSubtitle;
                if (textView3 == null) {
                    textView3 = null;
                }
                textView3.setVisibility(8);
                TextView textView4 = this.mHeaderTitle;
                if (textView4 == null) {
                    textView4 = null;
                }
                textView4.setGravity(8388627);
            } else {
                TextView textView5 = this.mHeaderSubtitle;
                if (textView5 == null) {
                    textView5 = null;
                }
                textView5.setVisibility(0);
                TextView textView6 = this.mHeaderSubtitle;
                if (textView6 == null) {
                    textView6 = null;
                }
                textView6.setText(headerSubTitle);
                TextView textView7 = this.mHeaderSubtitle;
                if (textView7 == null) {
                    textView7 = null;
                }
                textView7.setTextColor(this.mMediaSwitchingController.getColorScheme().getOnSurface());
                TextView textView8 = this.mHeaderTitle;
                if (textView8 == null) {
                    textView8 = null;
                }
                textView8.setGravity(0);
            }
        } else {
            if (textView == null) {
                textView = null;
            }
            textView.setVisibility(8);
            TextView textView9 = this.mHeaderSubtitle;
            if (textView9 == null) {
                textView9 = null;
            }
            textView9.setVisibility(8);
        }
        refreshQuickAccessShelf();
        Integer stopButtonStringRes = this.mMediaSwitchingController.getStopButtonStringRes();
        Button button = this.mStopButton;
        if (stopButtonStringRes != null) {
            if (button == null) {
                button = null;
            }
            Context context2 = this.mContext;
            if (context2 == null) {
                context2 = null;
            }
            button.setText(context2.getString(stopButtonStringRes.intValue()));
            Button button2 = this.mStopButton;
            if (button2 == null) {
                button2 = null;
            }
            button2.setVisibility(0);
        } else {
            if (button == null) {
                button = null;
            }
            button.setVisibility(8);
        }
        Button button3 = this.mStopButton;
        if (button3 == null) {
            button3 = null;
        }
        button3.setEnabled(true);
        Button button4 = this.mStopButton;
        if (button4 == null) {
            button4 = null;
        }
        ViewOnClickListenerC14561 viewOnClickListenerC14561 = new ViewOnClickListenerC14561(i2);
        viewOnClickListenerC14561.this$0 = this;
        VarHandle.storeStoreFence();
        button4.setOnClickListener(viewOnClickListenerC14561);
        MissingPermissionsWarning missingPermissionsWarning = this.mMediaSwitchingController.getMissingPermissionsWarning();
        ViewGroup viewGroup = this.mWarningSection;
        if (missingPermissionsWarning == null) {
            (viewGroup != null ? viewGroup : null).setVisibility(8);
        } else {
            if (viewGroup == null) {
                viewGroup = null;
            }
            viewGroup.setVisibility(0);
            String appName = missingPermissionsWarning.getAppName();
            TextView textView10 = this.mWarningTextView;
            if (textView10 == null) {
                textView10 = null;
            }
            Context context3 = this.mContext;
            if (context3 == null) {
                context3 = null;
            }
            textView10.setText(context3.getString(com.android.systemui.R.string.media_output_dialog_missing_permissions_warning, appName));
            Button button5 = this.mWarningFixButton;
            if (button5 == null) {
                button5 = null;
            }
            Context context4 = this.mContext;
            if (context4 == null) {
                context4 = null;
            }
            button5.setText(context4.getString(com.android.systemui.R.string.media_output_dialog_warning_button_fix, appName));
            Button button6 = this.mWarningFixButton;
            Button button7 = button6 != null ? button6 : null;
            ViewOnClickListenerC14561 viewOnClickListenerC145612 = new ViewOnClickListenerC14561(i);
            viewOnClickListenerC145612.this$0 = this;
            VarHandle.storeStoreFence();
            button7.setOnClickListener(viewOnClickListenerC145612);
        }
        MediaOutputAdapter mediaOutputAdapter = this.mAdapter;
        if (mediaOutputAdapter.mIsDragging) {
            this.mMediaSwitchingController.setRefreshing(false);
            this.mMediaSwitchingController.refreshDataSetIfNeeded();
            return;
        }
        int currentActivePosition = mediaOutputAdapter.getCurrentActivePosition();
        if (!z && currentActivePosition >= 0 && currentActivePosition < this.mAdapter.getItemCount()) {
            this.mAdapter.notifyItemChanged(currentActivePosition);
            return;
        }
        MediaOutputAdapter mediaOutputAdapter2 = this.mAdapter;
        mediaOutputAdapter2.getMMediaItemList().clear();
        mediaOutputAdapter2.getMMediaItemList().addAll(mediaOutputAdapter2.getMController().getMediaItemList());
        mediaOutputAdapter2.notifyDataSetChanged();
    }

    public final void refreshQuickAccessShelf() {
        boolean z;
        AudioSharingButtonState audioSharingButtonState = this.mMediaSwitchingController.getAudioSharingButtonState();
        MaterialButton materialButton = this.mAudioSharingButton;
        boolean z2 = true;
        if (audioSharingButtonState == null) {
            if (materialButton == null) {
                materialButton = null;
            }
            materialButton.setVisibility(8);
            z = false;
        } else {
            if (materialButton == null) {
                materialButton = null;
            }
            materialButton.setVisibility(0);
            materialButton.setText(audioSharingButtonState.getResId());
            materialButton.setActivated(audioSharingButtonState.isActive);
            ViewOnClickListenerC14561 viewOnClickListenerC14561 = new ViewOnClickListenerC14561(3);
            viewOnClickListenerC14561.this$0 = this;
            VarHandle.storeStoreFence();
            materialButton.setOnClickListener(viewOnClickListenerC14561);
            z = true;
        }
        boolean zHasConnectDeviceButton = this.mMediaSwitchingController.hasConnectDeviceButton();
        MaterialButton materialButton2 = this.mConnectDeviceButton;
        if (zHasConnectDeviceButton) {
            if (materialButton2 == null) {
                materialButton2 = null;
            }
            materialButton2.setVisibility(0);
            ViewOnClickListenerC14561 viewOnClickListenerC145612 = new ViewOnClickListenerC14561(4);
            viewOnClickListenerC145612.this$0 = this;
            VarHandle.storeStoreFence();
            materialButton2.setOnClickListener(viewOnClickListenerC145612);
        } else {
            if (materialButton2 == null) {
                materialButton2 = null;
            }
            materialButton2.setVisibility(8);
            z2 = z;
        }
        ViewGroup viewGroup = this.mQuickAccessShelf;
        (viewGroup != null ? viewGroup : null).setVisibility(z2 ? 0 : 8);
    }

    public final void setMDialogView(View view) {
        this.mDialogView = view;
    }

    public final void updateAppResourceIcon() {
        ImageView imageView;
        ImageView imageView2 = this.mAppResourceIconNormal;
        ImageView imageView3 = null;
        if (imageView2 == null) {
            imageView2 = null;
        }
        imageView2.setVisibility(8);
        ImageView imageView4 = this.mAppResourceIconSmall;
        if (imageView4 == null) {
            imageView4 = null;
        }
        imageView4.setVisibility(8);
        Drawable appIcon = this.mMediaSwitchingController.getAppIcon();
        if (!isSmallScreenHeight() ? (imageView = this.mAppResourceIconNormal) != null : (imageView = this.mAppResourceIconSmall) != null) {
            imageView3 = imageView;
        }
        if (!this.mIncludePlaybackAndAppMetadata || appIcon == null) {
            return;
        }
        imageView3.setColorFilter(this.mMediaSwitchingController.getColorScheme().getSecondary());
        imageView3.setImageDrawable(appIcon);
        imageView3.setVisibility(0);
    }

    public final void updateButtonBackgroundColorFilter() {
        MediaOutputColorScheme colorScheme = this.mMediaSwitchingController.getColorScheme();
        Button button = this.mDoneButton;
        if (button == null) {
            button = null;
        }
        Drawable background = button.getBackground();
        if (background != null) {
            background.setTint(colorScheme.getPrimary());
        }
        Button button2 = this.mDoneButton;
        if (button2 == null) {
            button2 = null;
        }
        button2.setTextColor(colorScheme.getOnPrimary());
        Button button3 = this.mStopButton;
        if (button3 == null) {
            button3 = null;
        }
        Drawable background2 = button3.getBackground();
        if (background2 != null) {
            background2.setTint(colorScheme.getOutlineVariant());
        }
        Button button4 = this.mStopButton;
        if (button4 == null) {
            button4 = null;
        }
        button4.setTextColor(colorScheme.getPrimary());
        MaterialButton materialButton = this.mConnectDeviceButton;
        if (materialButton == null) {
            materialButton = null;
        }
        materialButton.setTextColor(colorScheme.getOnSurfaceVariant());
        MaterialButton materialButton2 = this.mConnectDeviceButton;
        if (materialButton2 == null) {
            materialButton2 = null;
        }
        materialButton2.setStrokeColor(ColorStateList.valueOf(colorScheme.getOutlineVariant()));
        MaterialButton materialButton3 = this.mConnectDeviceButton;
        if (materialButton3 == null) {
            materialButton3 = null;
        }
        materialButton3.setIconTint(ColorStateList.valueOf(colorScheme.getPrimary()));
        MaterialButton materialButton4 = this.mAudioSharingButton;
        if (materialButton4 == null) {
            materialButton4 = null;
        }
        materialButton4.setTextColor(getButtonColorStateList(colorScheme.getOnSurfaceVariant(), colorScheme.getOnPrimary()));
        MaterialButton materialButton5 = this.mAudioSharingButton;
        if (materialButton5 == null) {
            materialButton5 = null;
        }
        materialButton5.setStrokeColor(getButtonColorStateList(colorScheme.getOutlineVariant(), colorScheme.getPrimary()));
        MaterialButton materialButton6 = this.mAudioSharingButton;
        if (materialButton6 == null) {
            materialButton6 = null;
        }
        materialButton6.setBackgroundTintList(getButtonColorStateList(colorScheme.getSurfaceContainer(), colorScheme.getPrimary()));
        MaterialButton materialButton7 = this.mAudioSharingButton;
        (materialButton7 != null ? materialButton7 : null).setIconTint(getButtonColorStateList(colorScheme.getPrimary(), colorScheme.getOnPrimary()));
    }

    public final void updateDialogBackgroundColor() {
        int surfaceContainer = this.mMediaSwitchingController.getColorScheme().getSurfaceContainer();
        Drawable background = getMDialogView().getBackground();
        if (background != null) {
            background.setTint(surfaceContainer);
        }
        ViewGroup viewGroup = this.mDeviceListLayout;
        if (viewGroup == null) {
            viewGroup = null;
        }
        viewGroup.setBackgroundColor(surfaceContainer);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void beforeDismiss(SystemUIDialog systemUIDialog) {
        this.mDismissing = true;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onStart(SystemUIDialog systemUIDialog) {
        this.mMediaSwitchingController.start(this);
    }

    public final void refresh() {
        refresh(false);
    }
}
