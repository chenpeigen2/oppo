package com.android.systemui.volume;

import android.app.Dialog;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.collection.ArraySet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.slice.ArrayUtils;
import androidx.slice.Slice;
import androidx.slice.SliceMetadata;
import androidx.slice.widget.SliceLiveData;
import com.android.settingslib.bluetooth.A2dpProfile;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelDialogDelegate implements SystemUIDialog.Delegate, LifecycleOwner {
    public final boolean mAboveStatusBar;
    public final ActivityStarter mActivityStarter;
    public final LocalBluetoothProfileManager mProfileManager;
    public boolean mSlicesReadyToLoad;
    public final SystemUIDialog.Factory mSystemUIDialogFactory;
    public RecyclerView mVolumePanelSlices;
    public VolumePanelSlicesAdapter mVolumePanelSlicesAdapter;
    public static final Uri REMOTE_MEDIA_SLICE_URI = new Uri.Builder().scheme("content").authority("com.android.settings.slices").appendPath("action").appendPath("remote_media").build();
    public static final Uri VOLUME_MEDIA_URI = new Uri.Builder().scheme("content").authority("com.android.settings.slices").appendPath("action").appendPath("media_volume").build();
    public static final Uri MEDIA_OUTPUT_INDICATOR_SLICE_URI = new Uri.Builder().scheme("content").authority("com.android.settings.slices").appendPath("intent").appendPath("media_output_indicator").build();
    public static final Uri VOLUME_CALL_URI = new Uri.Builder().scheme("content").authority("com.android.settings.slices").appendPath("action").appendPath("call_volume").build();
    public static final Uri VOLUME_RINGER_URI = new Uri.Builder().scheme("content").authority("com.android.settings.slices").appendPath("action").appendPath("ring_volume").build();
    public static final Uri VOLUME_ALARM_URI = new Uri.Builder().scheme("content").authority("com.android.settings.slices").appendPath("action").appendPath("alarm_volume").build();
    public final Handler mHandler = new Handler(Looper.getMainLooper());
    public final Map mSliceLiveData = new LinkedHashMap();
    public final HashSet mLoadedSlices = new HashSet();
    public final LifecycleRegistry mLifecycleRegistry = new LifecycleRegistry(this);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        VolumePanelDialogDelegate create(LocalBluetoothProfileManager localBluetoothProfileManager, boolean z);
    }

    public static /* synthetic */ void $r8$lambda$PRRp5oE4VBfbv6IOJiV3J1gjzdQ(VolumePanelDialogDelegate volumePanelDialogDelegate, Uri uri, SystemUIDialog systemUIDialog) {
        volumePanelDialogDelegate.mLoadedSlices.add(uri);
        volumePanelDialogDelegate.setupAdapterWhenReady(systemUIDialog);
    }

    public static void $r8$lambda$coWAM5LSuEnGZjdfT0OXspbqj8M(VolumePanelDialogDelegate volumePanelDialogDelegate, Uri uri, SystemUIDialog systemUIDialog, Slice slice) {
        if (volumePanelDialogDelegate.mLoadedSlices.contains(uri)) {
            return;
        }
        StringBuilder sb = new StringBuilder("received slice: ");
        sb.append(slice == null ? null : slice.getUri());
        Log.d("VolumePanelDialog", sb.toString());
        SliceMetadata sliceMetadataFrom = SliceMetadata.from(systemUIDialog.getContext(), slice);
        if (slice == null || ArrayUtils.contains(sliceMetadataFrom.mSlice.mHints, LockScreenStatisticUtil.REPORT_ERROR)) {
            if (!volumePanelDialogDelegate.removeSliceLiveData(uri)) {
                volumePanelDialogDelegate.mLoadedSlices.add(uri);
            }
        } else if (sliceMetadataFrom.getLoadingState() == 2) {
            volumePanelDialogDelegate.mLoadedSlices.add(uri);
        } else {
            Handler handler = volumePanelDialogDelegate.mHandler;
            VolumePanelDialogDelegate$$ExternalSyntheticLambda5 volumePanelDialogDelegate$$ExternalSyntheticLambda5 = new VolumePanelDialogDelegate$$ExternalSyntheticLambda5();
            volumePanelDialogDelegate$$ExternalSyntheticLambda5.f$0 = volumePanelDialogDelegate;
            volumePanelDialogDelegate$$ExternalSyntheticLambda5.f$1 = uri;
            volumePanelDialogDelegate$$ExternalSyntheticLambda5.f$2 = systemUIDialog;
            VarHandle.storeStoreFence();
            handler.postDelayed(volumePanelDialogDelegate$$ExternalSyntheticLambda5, 200L);
        }
        volumePanelDialogDelegate.setupAdapterWhenReady(systemUIDialog);
    }

    public VolumePanelDialogDelegate(ActivityStarter activityStarter, SystemUIDialog.Factory factory, LocalBluetoothProfileManager localBluetoothProfileManager, boolean z) {
        this.mActivityStarter = activityStarter;
        this.mSystemUIDialogFactory = factory;
        this.mProfileManager = localBluetoothProfileManager;
        this.mAboveStatusBar = z;
    }

    private void setupAdapterWhenReady(SystemUIDialog systemUIDialog) {
        if (this.mLoadedSlices.size() != this.mSliceLiveData.size() || this.mSlicesReadyToLoad) {
            return;
        }
        this.mSlicesReadyToLoad = true;
        Map map = this.mSliceLiveData;
        VolumePanelSlicesAdapter volumePanelSlicesAdapter = new VolumePanelSlicesAdapter();
        volumePanelSlicesAdapter.mLifecycleOwner = this;
        volumePanelSlicesAdapter.mSliceLiveData = new ArrayList(map.values());
        VarHandle.storeStoreFence();
        this.mVolumePanelSlicesAdapter = volumePanelSlicesAdapter;
        VolumePanelDialogDelegate$$ExternalSyntheticLambda0 volumePanelDialogDelegate$$ExternalSyntheticLambda0 = new VolumePanelDialogDelegate$$ExternalSyntheticLambda0();
        volumePanelDialogDelegate$$ExternalSyntheticLambda0.f$0 = systemUIDialog;
        VarHandle.storeStoreFence();
        volumePanelSlicesAdapter.setOnSliceActionListener(volumePanelDialogDelegate$$ExternalSyntheticLambda0);
        if (this.mSliceLiveData.size() < 4) {
            this.mVolumePanelSlices.setMinimumHeight(0);
        }
        this.mVolumePanelSlices.setAdapter(this.mVolumePanelSlicesAdapter);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.mSystemUIDialogFactory;
        return factory.create(factory.mContext, this);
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

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        A2dpProfile a2dpProfile;
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        Log.d("VolumePanelDialog", "onCreate");
        if (!this.mAboveStatusBar) {
            systemUIDialog.getWindow().setType(2038);
        }
        Uri uri = null;
        View viewInflate = LayoutInflater.from(systemUIDialog.getContext()).inflate(R.layout.volume_panel_dialog, (ViewGroup) null);
        systemUIDialog.getWindow().setContentView(viewInflate);
        Button button = (Button) viewInflate.findViewById(R.id.done_button);
        VolumePanelDialogDelegate$$ExternalSyntheticLambda1 volumePanelDialogDelegate$$ExternalSyntheticLambda1 = new VolumePanelDialogDelegate$$ExternalSyntheticLambda1();
        volumePanelDialogDelegate$$ExternalSyntheticLambda1.f$0 = systemUIDialog;
        VarHandle.storeStoreFence();
        button.setOnClickListener(volumePanelDialogDelegate$$ExternalSyntheticLambda1);
        Button button2 = (Button) viewInflate.findViewById(R.id.settings_button);
        VolumePanelDialogDelegate$$ExternalSyntheticLambda2 volumePanelDialogDelegate$$ExternalSyntheticLambda2 = new VolumePanelDialogDelegate$$ExternalSyntheticLambda2();
        volumePanelDialogDelegate$$ExternalSyntheticLambda2.f$0 = this;
        volumePanelDialogDelegate$$ExternalSyntheticLambda2.f$1 = systemUIDialog;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(volumePanelDialogDelegate$$ExternalSyntheticLambda2);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.volume_panel_parent_layout);
        this.mVolumePanelSlices = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(systemUIDialog.getContext()));
        this.mSliceLiveData.clear();
        this.mLoadedSlices.clear();
        ArrayList arrayList = new ArrayList();
        arrayList.add(REMOTE_MEDIA_SLICE_URI);
        arrayList.add(VOLUME_MEDIA_URI);
        LocalBluetoothProfileManager localBluetoothProfileManager = this.mProfileManager;
        BluetoothDevice activeDevice = (localBluetoothProfileManager == null || (a2dpProfile = localBluetoothProfileManager.getA2dpProfile()) == null) ? null : a2dpProfile.getActiveDevice();
        if (activeDevice != null) {
            int iWidth = systemUIDialog.getWindow().getWindowManager().getCurrentWindowMetrics().getBounds().width() - (systemUIDialog.getContext().getResources().getDimensionPixelSize(R.dimen.volume_panel_slice_horizontal_padding) * 2);
            String fastPairCustomizedField = BluetoothUtils.getFastPairCustomizedField(activeDevice, "HEARABLE_CONTROL_SLICE_WITH_WIDTH");
            if (!TextUtils.isEmpty(fastPairCustomizedField)) {
                try {
                    uri = Uri.parse(fastPairCustomizedField + iWidth);
                } catch (NullPointerException unused) {
                    Log.d("VolumePanelDialog", "unable to parse extra control uri");
                }
            }
        }
        if (uri != null) {
            Log.d("VolumePanelDialog", "add extra control slice");
            arrayList.add(uri);
        }
        arrayList.add(MEDIA_OUTPUT_INDICATOR_SLICE_URI);
        arrayList.add(VOLUME_CALL_URI);
        arrayList.add(VOLUME_RINGER_URI);
        arrayList.add(VOLUME_ALARM_URI);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Uri uri2 = (Uri) obj;
            Context context = systemUIDialog.getContext();
            VolumePanelDialogDelegate$$ExternalSyntheticLambda3 volumePanelDialogDelegate$$ExternalSyntheticLambda3 = new VolumePanelDialogDelegate$$ExternalSyntheticLambda3();
            volumePanelDialogDelegate$$ExternalSyntheticLambda3.f$0 = this;
            volumePanelDialogDelegate$$ExternalSyntheticLambda3.f$1 = uri2;
            VarHandle.storeStoreFence();
            ArraySet arraySet = SliceLiveData.SUPPORTED_SPECS;
            SliceLiveData.SliceLiveDataImpl sliceLiveDataImpl = new SliceLiveData.SliceLiveDataImpl(context.getApplicationContext(), uri2, volumePanelDialogDelegate$$ExternalSyntheticLambda3);
            this.mSliceLiveData.put(uri2, sliceLiveDataImpl);
            VolumePanelDialogDelegate$$ExternalSyntheticLambda4 volumePanelDialogDelegate$$ExternalSyntheticLambda4 = new VolumePanelDialogDelegate$$ExternalSyntheticLambda4();
            volumePanelDialogDelegate$$ExternalSyntheticLambda4.f$0 = this;
            volumePanelDialogDelegate$$ExternalSyntheticLambda4.f$1 = uri2;
            volumePanelDialogDelegate$$ExternalSyntheticLambda4.f$2 = systemUIDialog;
            VarHandle.storeStoreFence();
            sliceLiveDataImpl.observe(this, volumePanelDialogDelegate$$ExternalSyntheticLambda4);
        }
        this.mLifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStart(Dialog dialog) {
        Log.d("VolumePanelDialog", "onStart");
        Lifecycle.State state = Lifecycle.State.STARTED;
        LifecycleRegistry lifecycleRegistry = this.mLifecycleRegistry;
        lifecycleRegistry.setCurrentState(state);
        lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStop(Dialog dialog) {
        Log.d("VolumePanelDialog", "onStop");
        this.mLifecycleRegistry.setCurrentState(Lifecycle.State.DESTROYED);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }

    public final boolean removeSliceLiveData(Uri uri) {
        if (!uri.equals(MEDIA_OUTPUT_INDICATOR_SLICE_URI)) {
            Log.d("VolumePanelDialog", "remove uri: " + uri);
            z = this.mSliceLiveData.remove(uri) != null;
            VolumePanelSlicesAdapter volumePanelSlicesAdapter = this.mVolumePanelSlicesAdapter;
            if (volumePanelSlicesAdapter != null) {
                ArrayList arrayList = new ArrayList(this.mSliceLiveData.values());
                volumePanelSlicesAdapter.mSliceLiveData.clear();
                volumePanelSlicesAdapter.mSliceLiveData.addAll(arrayList);
                volumePanelSlicesAdapter.notifyDataSetChanged();
            }
        }
        return z;
    }
}
