package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeAudioContentMetadata;
import android.bluetooth.BluetoothLeBroadcast;
import android.bluetooth.BluetoothLeBroadcastAssistant;
import android.bluetooth.BluetoothLeBroadcastMetadata;
import android.bluetooth.BluetoothLeBroadcastReceiveState;
import android.bluetooth.BluetoothLeBroadcastSubgroup;
import android.bluetooth.BluetoothProfile;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.UserManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import com.google.protobuf.DescriptorProtos;
import com.oplus.compatui.FantasyWindowDBConstants;
import java.lang.invoke.VarHandle;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LocalBluetoothLeBroadcast implements LocalBluetoothProfile {
    public static final Uri[] SETTINGS_URIS = {Settings.Secure.getUriFor("bluetooth_le_broadcast_name"), Settings.Secure.getUriFor("bluetooth_le_broadcast_program_info"), Settings.Secure.getUriFor("bluetooth_le_broadcast_code"), Settings.Secure.getUriFor("bluetooth_le_broadcast_app_source_name"), Settings.Secure.getUriFor("bluetooth_le_broadcast_improve_compatibility")};
    public BluetoothLeAudioContentMetadata mBluetoothLeAudioContentMetadata;
    public BluetoothLeBroadcastMetadata mBluetoothLeBroadcastMetadata;
    public final AnonymousClass3 mBroadcastAssistantCallback;
    public final AnonymousClass2 mBroadcastCallback;
    public byte[] mBroadcastCode;
    public String mBroadcastName;
    public final ContentResolver mContentResolver;
    public final Context mContext;
    public final Executor mExecutor;
    public final boolean mIsWorkProfile;
    public final LocalBluetoothProfileManager mProfileManager;
    public String mProgramInfo;
    public BluetoothLeBroadcast mServiceBroadcast;
    public BluetoothLeBroadcastAssistant mServiceBroadcastAssistant;
    public final AnonymousClass1 mServiceListener;
    public final BroadcastSettingsObserver mSettingsObserver;
    public int mBroadcastId = -1;
    public String mAppSourceName = "";
    public String mNewAppSourceName = "";
    public boolean mIsBroadcastProfileReady = false;
    public boolean mIsBroadcastAssistantProfileReady = false;
    public boolean mImproveCompatibility = false;
    public final ConcurrentHashMap mCachedBroadcastCallbackExecutorMap = new ConcurrentHashMap();
    public final Set mLocalSinksPendingSourceRemoval = new HashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements BluetoothProfile.ServiceListener {
        public /* synthetic */ LocalBluetoothLeBroadcast this$0;

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "Bluetooth service connected: ", "LocalBluetoothLeBroadcast");
            if (i == 26) {
                LocalBluetoothLeBroadcast localBluetoothLeBroadcast = this.this$0;
                if (!localBluetoothLeBroadcast.mIsBroadcastProfileReady) {
                    localBluetoothLeBroadcast.mServiceBroadcast = (BluetoothLeBroadcast) bluetoothProfile;
                    localBluetoothLeBroadcast.mIsBroadcastProfileReady = true;
                    localBluetoothLeBroadcast.registerServiceCallBack(localBluetoothLeBroadcast.mExecutor, localBluetoothLeBroadcast.mBroadcastCallback);
                    List<BluetoothLeBroadcastMetadata> allBroadcastMetadata = this.this$0.getAllBroadcastMetadata();
                    if (!allBroadcastMetadata.isEmpty()) {
                        this.this$0.updateBroadcastInfoFromBroadcastMetadata(allBroadcastMetadata.get(0));
                    }
                    LocalBluetoothLeBroadcast localBluetoothLeBroadcast2 = this.this$0;
                    if (localBluetoothLeBroadcast2.mContentResolver == null) {
                        Log.d("LocalBluetoothLeBroadcast", "mContentResolver is null");
                    } else {
                        for (Uri uri : LocalBluetoothLeBroadcast.SETTINGS_URIS) {
                            localBluetoothLeBroadcast2.mContentResolver.registerContentObserver(uri, false, localBluetoothLeBroadcast2.mSettingsObserver);
                        }
                    }
                    Log.d("LocalBluetoothLeBroadcast", "onServiceConnected: register mCachedBroadcastCallbackExecutorMap = " + this.this$0.mCachedBroadcastCallbackExecutorMap);
                    ConcurrentHashMap concurrentHashMap = this.this$0.mCachedBroadcastCallbackExecutorMap;
                    LocalBluetoothLeBroadcast$1$$ExternalSyntheticLambda0 localBluetoothLeBroadcast$1$$ExternalSyntheticLambda0 = new LocalBluetoothLeBroadcast$1$$ExternalSyntheticLambda0();
                    localBluetoothLeBroadcast$1$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    concurrentHashMap.forEach(localBluetoothLeBroadcast$1$$ExternalSyntheticLambda0);
                    return;
                }
            }
            if (i == 29) {
                LocalBluetoothLeBroadcast localBluetoothLeBroadcast3 = this.this$0;
                if (localBluetoothLeBroadcast3.mIsBroadcastAssistantProfileReady) {
                    return;
                }
                localBluetoothLeBroadcast3.mIsBroadcastAssistantProfileReady = true;
                BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = (BluetoothLeBroadcastAssistant) bluetoothProfile;
                localBluetoothLeBroadcast3.mServiceBroadcastAssistant = bluetoothLeBroadcastAssistant;
                Executor executor = localBluetoothLeBroadcast3.mExecutor;
                AnonymousClass3 anonymousClass3 = localBluetoothLeBroadcast3.mBroadcastAssistantCallback;
                if (bluetoothLeBroadcastAssistant == null) {
                    Log.d("LocalBluetoothLeBroadcast", "registerBroadcastAssistantCallback failed, proxy not attached.");
                } else {
                    bluetoothLeBroadcastAssistant.registerCallback(executor, anonymousClass3);
                }
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public final void onServiceDisconnected(int i) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "Bluetooth service disconnected: ", "LocalBluetoothLeBroadcast");
            if (i == 26) {
                LocalBluetoothLeBroadcast localBluetoothLeBroadcast = this.this$0;
                if (localBluetoothLeBroadcast.mIsBroadcastProfileReady) {
                    localBluetoothLeBroadcast.mIsBroadcastProfileReady = false;
                    LocalBluetoothLeBroadcast.m5352$$Nest$mnotifyBroadcastStateChange(localBluetoothLeBroadcast, 2);
                    LocalBluetoothLeBroadcast localBluetoothLeBroadcast2 = this.this$0;
                    localBluetoothLeBroadcast2.unregisterServiceCallBack(localBluetoothLeBroadcast2.mBroadcastCallback);
                    this.this$0.mCachedBroadcastCallbackExecutorMap.clear();
                    LocalBluetoothLeBroadcast localBluetoothLeBroadcast3 = this.this$0;
                    Log.d("LocalBluetoothLeBroadcast", "resetCacheInfo:");
                    localBluetoothLeBroadcast3.setAppSourceName("", true);
                    localBluetoothLeBroadcast3.mBluetoothLeBroadcastMetadata = null;
                    localBluetoothLeBroadcast3.mBroadcastId = -1;
                }
            }
            if (i == 29) {
                LocalBluetoothLeBroadcast localBluetoothLeBroadcast4 = this.this$0;
                if (localBluetoothLeBroadcast4.mIsBroadcastAssistantProfileReady) {
                    localBluetoothLeBroadcast4.mIsBroadcastAssistantProfileReady = false;
                    AnonymousClass3 anonymousClass3 = localBluetoothLeBroadcast4.mBroadcastAssistantCallback;
                    BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = localBluetoothLeBroadcast4.mServiceBroadcastAssistant;
                    if (bluetoothLeBroadcastAssistant == null) {
                        Log.d("LocalBluetoothLeBroadcast", "unregisterBroadcastAssistantCallback, proxy not attched.");
                    } else {
                        bluetoothLeBroadcastAssistant.unregisterCallback(anonymousClass3);
                    }
                }
            }
            LocalBluetoothLeBroadcast localBluetoothLeBroadcast5 = this.this$0;
            if (localBluetoothLeBroadcast5.mIsBroadcastAssistantProfileReady || localBluetoothLeBroadcast5.mIsBroadcastProfileReady) {
                return;
            }
            ContentResolver contentResolver = localBluetoothLeBroadcast5.mContentResolver;
            if (contentResolver == null) {
                Log.d("LocalBluetoothLeBroadcast", "mContentResolver is null");
            } else {
                contentResolver.unregisterContentObserver(localBluetoothLeBroadcast5.mSettingsObserver);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass2 implements BluetoothLeBroadcast.Callback {
        public /* synthetic */ LocalBluetoothLeBroadcast this$0;

        public final void onBroadcastMetadataChanged(int i, BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "onBroadcastMetadataChanged(), broadcastId = ", "LocalBluetoothLeBroadcast");
            this.this$0.setLatestBluetoothLeBroadcastMetadata(bluetoothLeBroadcastMetadata);
        }

        public final void onBroadcastStartFailed(int i) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "onBroadcastStartFailed(), reason = ", "LocalBluetoothLeBroadcast");
        }

        public final void onBroadcastStarted(int i, int i2) {
            ExifInterface$$ExternalSyntheticOutline1.m("onBroadcastStarted(), reason = ", i, i2, ", broadcastId = ", "LocalBluetoothLeBroadcast");
            this.this$0.setLatestBroadcastId(i2);
            LocalBluetoothLeBroadcast localBluetoothLeBroadcast = this.this$0;
            localBluetoothLeBroadcast.setAppSourceName(localBluetoothLeBroadcast.mNewAppSourceName, true);
            LocalBluetoothLeBroadcast.m5352$$Nest$mnotifyBroadcastStateChange(this.this$0, 1);
        }

        public final void onBroadcastStopFailed(int i) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "onBroadcastStopFailed(), reason = ", "LocalBluetoothLeBroadcast");
        }

        public final void onBroadcastStopped(int i, int i2) {
            ExifInterface$$ExternalSyntheticOutline1.m("onBroadcastStopped(), reason = ", i, i2, ", broadcastId = ", "LocalBluetoothLeBroadcast");
            LocalBluetoothLeBroadcast.m5352$$Nest$mnotifyBroadcastStateChange(this.this$0, 2);
            LocalBluetoothLeBroadcast localBluetoothLeBroadcast = this.this$0;
            Log.d("LocalBluetoothLeBroadcast", "stopLocalSourceReceivers()");
            for (BluetoothDevice bluetoothDevice : localBluetoothLeBroadcast.mServiceBroadcastAssistant.getConnectedDevices()) {
                for (BluetoothLeBroadcastReceiveState bluetoothLeBroadcastReceiveState : localBluetoothLeBroadcast.mServiceBroadcastAssistant.getAllSources(bluetoothDevice)) {
                    if (bluetoothLeBroadcastReceiveState.getBroadcastId() == localBluetoothLeBroadcast.getLatestBroadcastId()) {
                        localBluetoothLeBroadcast.mLocalSinksPendingSourceRemoval.add(bluetoothDevice);
                        localBluetoothLeBroadcast.mServiceBroadcastAssistant.removeSource(bluetoothDevice, bluetoothLeBroadcastReceiveState.getSourceId());
                    }
                }
            }
            LocalBluetoothLeBroadcast localBluetoothLeBroadcast2 = this.this$0;
            Log.d("LocalBluetoothLeBroadcast", "resetCacheInfo:");
            localBluetoothLeBroadcast2.setAppSourceName("", true);
            localBluetoothLeBroadcast2.mBluetoothLeBroadcastMetadata = null;
            localBluetoothLeBroadcast2.mBroadcastId = -1;
        }

        public final void onBroadcastUpdateFailed(int i, int i2) {
            ExifInterface$$ExternalSyntheticOutline1.m("onBroadcastUpdateFailed(), reason = ", i, i2, ", broadcastId = ", "LocalBluetoothLeBroadcast");
        }

        public final void onBroadcastUpdated(int i, int i2) {
            ExifInterface$$ExternalSyntheticOutline1.m("onBroadcastUpdated(), reason = ", i, i2, ", broadcastId = ", "LocalBluetoothLeBroadcast");
            this.this$0.setLatestBroadcastId(i2);
            LocalBluetoothLeBroadcast localBluetoothLeBroadcast = this.this$0;
            localBluetoothLeBroadcast.setAppSourceName(localBluetoothLeBroadcast.mNewAppSourceName, true);
        }

        public final void onPlaybackStarted(int i, int i2) {
        }

        public final void onPlaybackStopped(int i, int i2) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass3 implements BluetoothLeBroadcastAssistant.Callback {
        public /* synthetic */ LocalBluetoothLeBroadcast this$0;

        public final void onReceiveStateChanged(BluetoothDevice bluetoothDevice, int i, BluetoothLeBroadcastReceiveState bluetoothLeBroadcastReceiveState) {
            Set set;
            Log.d("LocalBluetoothLeBroadcast", "onReceiveStateChanged(), sink = " + bluetoothDevice + ", sourceId = " + i + ", state = " + bluetoothLeBroadcastReceiveState);
            LocalBluetoothLeBroadcast localBluetoothLeBroadcast = this.this$0;
            if (localBluetoothLeBroadcast.mIsWorkProfile) {
                Log.d("LocalBluetoothLeBroadcast", "Skip notifyPrivateBroadcastReceived for work profile.");
                return;
            }
            if (!localBluetoothLeBroadcast.mContext.getPackageName().equals("com.android.systemui")) {
                Log.d("LocalBluetoothLeBroadcast", "Skip notifyPrivateBroadcastReceived, not triggered by SystemUI.");
                return;
            }
            int broadcastId = bluetoothLeBroadcastReceiveState.getBroadcastId();
            LocalBluetoothLeBroadcast localBluetoothLeBroadcast2 = this.this$0;
            if (broadcastId == localBluetoothLeBroadcast2.mBroadcastId || !localBluetoothLeBroadcast2.mLocalSinksPendingSourceRemoval.isEmpty()) {
                Log.d("LocalBluetoothLeBroadcast", "Skip notifyPrivateBroadcastReceived, onReceiveStateChanged triggered by personal audio sharing.");
                return;
            }
            LocalBluetoothProfileManager localBluetoothProfileManager = this.this$0.mProfileManager;
            HashSet hashSet = LocalBluetoothLeBroadcastAssistant.UNKNOWN_CHANNEL;
            boolean zAnyMatch = bluetoothLeBroadcastReceiveState.getBisSyncState().stream().anyMatch(new LocalBluetoothLeBroadcastAssistant$$ExternalSyntheticLambda0());
            int i2 = 2;
            LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState = LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState.DECRYPTION_FAILED;
            LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState2 = LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState.STREAMING;
            LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState3 = LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState.PAUSED;
            LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState4 = zAnyMatch ? localBluetoothLeBroadcastSourceState2 : (bluetoothLeBroadcastReceiveState.getPaSyncState() == 2 && bluetoothLeBroadcastReceiveState.getBigEncryptionState() == 3) ? localBluetoothLeBroadcastSourceState : !bluetoothLeBroadcastReceiveState.getSourceDevice().getAddress().equals("00:00:00:00:00:00") ? localBluetoothLeBroadcastSourceState3 : LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState.UNKNOWN;
            List list = BluetoothUtils.BLUETOOTH_DEVICE_CLASS_HEADSET;
            LocalBluetoothLeBroadcastAssistant leAudioBroadcastAssistantProfile = localBluetoothProfileManager.getLeAudioBroadcastAssistantProfile();
            if (leAudioBroadcastAssistantProfile == null) {
                Log.w("BluetoothUtils", "getSelectedChannelIndex(): assistant is null");
                set = LocalBluetoothLeBroadcastAssistant.UNKNOWN_CHANNEL;
            } else {
                BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = leAudioBroadcastAssistantProfile.mService;
                BluetoothLeBroadcastMetadata sourceMetadata = null;
                if (bluetoothLeBroadcastAssistant == null) {
                    Log.d("LocalBluetoothLeBroadcastAssistant", "The BluetoothLeBroadcastAssistant is null");
                } else {
                    try {
                        sourceMetadata = bluetoothLeBroadcastAssistant.getSourceMetadata(bluetoothDevice, i);
                    } catch (IllegalArgumentException | NoSuchMethodError e) {
                        Log.w("LocalBluetoothLeBroadcastAssistant", "Error calling getSourceMetadata()", e);
                    }
                }
                if (sourceMetadata == null) {
                    Log.w("BluetoothUtils", "getSelectedChannelIndex(): metadata is null");
                    set = LocalBluetoothLeBroadcastAssistant.UNKNOWN_CHANNEL;
                } else {
                    List subgroups = sourceMetadata.getSubgroups();
                    if (subgroups == null || subgroups.isEmpty()) {
                        Log.d("BluetoothUtils", "getSelectedChannelIndex(): subgroup is null or empty");
                        set = LocalBluetoothLeBroadcastAssistant.UNKNOWN_CHANNEL;
                    } else {
                        set = (Set) ((BluetoothLeBroadcastSubgroup) subgroups.getFirst()).getChannels().stream().filter(new BluetoothUtils$$ExternalSyntheticLambda7(i2)).map(new BluetoothUtils$$ExternalSyntheticLambda1(1)).collect(Collectors.toSet());
                    }
                }
            }
            LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState5 = LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState.PAUSED_BY_RECEIVER;
            Pair pairCreate = (localBluetoothLeBroadcastSourceState4 == localBluetoothLeBroadcastSourceState3 && set.isEmpty()) ? Pair.create(localBluetoothLeBroadcastSourceState5, set) : Pair.create(localBluetoothLeBroadcastSourceState4, set);
            LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState6 = (LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState) pairCreate.first;
            Set set2 = (Set) pairCreate.second;
            if (localBluetoothLeBroadcastSourceState6 == localBluetoothLeBroadcastSourceState2 || localBluetoothLeBroadcastSourceState6 == localBluetoothLeBroadcastSourceState || localBluetoothLeBroadcastSourceState6 == localBluetoothLeBroadcastSourceState3 || localBluetoothLeBroadcastSourceState6 == localBluetoothLeBroadcastSourceState5) {
                List subgroupMetadata = bluetoothLeBroadcastReceiveState.getSubgroupMetadata();
                String programInfo = subgroupMetadata.isEmpty() ? "" : ((BluetoothLeAudioContentMetadata) subgroupMetadata.getFirst()).getProgramInfo();
                LocalBluetoothLeBroadcast localBluetoothLeBroadcast3 = this.this$0;
                int broadcastId2 = bluetoothLeBroadcastReceiveState.getBroadcastId();
                String str = programInfo == null ? "" : programInfo;
                PrivateBroadcastReceiveData privateBroadcastReceiveData = new PrivateBroadcastReceiveData(bluetoothDevice, i, broadcastId2, str, localBluetoothLeBroadcastSourceState6, set2);
                Intent intent = new Intent("com.android.settings.action.BLUETOOTH_LE_AUDIO_PRIVATE_BROADCAST_RECEIVED");
                intent.putExtra("RECEIVE_DATA", privateBroadcastReceiveData);
                intent.setPackage(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS);
                Log.d("LocalBluetoothLeBroadcast", "notifyPrivateBroadcastReceived for sink = " + bluetoothDevice + " with sourceId = " + i + " state = " + localBluetoothLeBroadcastSourceState6 + " selectedChannelIndex = " + set2 + " programInfo = " + str + " broadcastId = " + broadcastId2);
                localBluetoothLeBroadcast3.mContext.sendBroadcast(intent);
            }
        }

        public final void onSearchStartFailed(int i) {
        }

        public final void onSearchStarted(int i) {
        }

        public final void onSearchStopFailed(int i) {
        }

        public final void onSearchStopped(int i) {
        }

        public final void onSourceAddFailed(BluetoothDevice bluetoothDevice, BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata, int i) {
            Log.d("LocalBluetoothLeBroadcast", "onSourceAddFailed(), sink = " + bluetoothDevice + ", reason = " + i + ", source = " + bluetoothLeBroadcastMetadata);
        }

        public final void onSourceAdded(BluetoothDevice bluetoothDevice, int i, int i2) {
            StringBuilder sb = new StringBuilder("onSourceAdded(), sink = ");
            sb.append(bluetoothDevice);
            sb.append(", reason = ");
            sb.append(i2);
            sb.append(", sourceId = ");
            Fragment$5$$ExternalSyntheticOutline0.m(i, "LocalBluetoothLeBroadcast", sb);
        }

        public final void onSourceFound(BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
        }

        public final void onSourceModified(BluetoothDevice bluetoothDevice, int i, int i2) {
        }

        public final void onSourceModifyFailed(BluetoothDevice bluetoothDevice, int i, int i2) {
        }

        public final void onSourceRemoveFailed(BluetoothDevice bluetoothDevice, int i, int i2) {
            StringBuilder sb = new StringBuilder("onSourceRemoveFailed(), sink = ");
            sb.append(bluetoothDevice);
            sb.append(", reason = ");
            sb.append(i2);
            sb.append(", sourceId = ");
            Fragment$5$$ExternalSyntheticOutline0.m(i, "LocalBluetoothLeBroadcast", sb);
        }

        public final void onSourceRemoved(BluetoothDevice bluetoothDevice, int i, int i2) {
            StringBuilder sb = new StringBuilder("onSourceRemoved(), sink = ");
            sb.append(bluetoothDevice);
            sb.append(", reason = ");
            sb.append(i2);
            sb.append(", sourceId = ");
            Fragment$5$$ExternalSyntheticOutline0.m(i, "LocalBluetoothLeBroadcast", sb);
            this.this$0.mLocalSinksPendingSourceRemoval.remove(bluetoothDevice);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class BroadcastSettingsObserver extends ContentObserver {
        public BroadcastSettingsObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            Log.d("LocalBluetoothLeBroadcast", "BroadcastSettingsObserver: onChange");
            LocalBluetoothLeBroadcast.this.updateBroadcastInfoFromContentProvider();
        }
    }

    /* renamed from: -$$Nest$mnotifyBroadcastStateChange, reason: not valid java name */
    public static void m5352$$Nest$mnotifyBroadcastStateChange(LocalBluetoothLeBroadcast localBluetoothLeBroadcast, int i) {
        String packageName = localBluetoothLeBroadcast.mContext.getPackageName();
        if (!packageName.equals(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS) && !packageName.equals("com.android.systemui")) {
            Log.d("LocalBluetoothLeBroadcast", "Skip notifyBroadcastStateChange, not triggered by Settings or SystemUI.");
            return;
        }
        if (localBluetoothLeBroadcast.mIsWorkProfile) {
            Log.d("LocalBluetoothLeBroadcast", "Skip notifyBroadcastStateChange, not triggered for work profile.");
            return;
        }
        Intent intent = new Intent("com.android.settings.action.BLUETOOTH_LE_AUDIO_SHARING_STATE_CHANGE");
        intent.putExtra("BLUETOOTH_LE_AUDIO_SHARING_STATE", i);
        intent.setPackage(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS);
        Log.d("LocalBluetoothLeBroadcast", "notifyBroadcastStateChange for state = " + i + " by pkg = " + packageName);
        localBluetoothLeBroadcast.mContext.sendBroadcast(intent);
    }

    public LocalBluetoothLeBroadcast(Context context, Handler handler, LocalBluetoothProfileManager localBluetoothProfileManager) {
        boolean z = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBroadcastCallback = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBroadcastAssistantCallback = anonymousClass3;
        this.mContext = context;
        this.mProfileManager = localBluetoothProfileManager;
        this.mExecutor = Executors.newSingleThreadExecutor();
        new BluetoothLeAudioContentMetadata.Builder();
        this.mContentResolver = context.getContentResolver();
        this.mSettingsObserver = new BroadcastSettingsObserver(new Handler(Looper.getMainLooper()));
        updateBroadcastInfoFromContentProvider();
        BluetoothProfileListenerProxy bluetoothProfileListenerProxy = new BluetoothProfileListenerProxy(anonymousClass1, handler);
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, bluetoothProfileListenerProxy, 26);
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, bluetoothProfileListenerProxy, 29);
        UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
        if (userManager != null && userManager.isManagedProfile()) {
            z = true;
        }
        this.mIsWorkProfile = z;
    }

    private byte[] getDefaultValueOfBroadcastCode() {
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder(16);
        for (int i = 0; i < 16; i++) {
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{}|;:,.<>?/".charAt(secureRandom.nextInt(89)));
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    private String getDefaultValueOfBroadcastName() {
        int iNextInt = ThreadLocalRandom.current().nextInt(1000, DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE);
        String name = BluetoothAdapter.getDefaultAdapter().getName();
        if (name == null || name.isEmpty()) {
            name = "Broadcast";
        }
        StringBuilder sb = new StringBuilder();
        if (name.length() >= 27) {
            name = name.substring(0, 27);
        }
        sb.append(name);
        sb.append("_");
        sb.append(iNextInt);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLatestBluetoothLeBroadcastMetadata(BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
        if (bluetoothLeBroadcastMetadata == null || bluetoothLeBroadcastMetadata.getBroadcastId() != this.mBroadcastId) {
            return;
        }
        this.mBluetoothLeBroadcastMetadata = bluetoothLeBroadcastMetadata;
        updateBroadcastInfoFromBroadcastMetadata(bluetoothLeBroadcastMetadata);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLatestBroadcastId(int i) {
        ExifInterface$$ExternalSyntheticOutline1.m(i, "setLatestBroadcastId: mBroadcastId is ", "LocalBluetoothLeBroadcast");
        this.mBroadcastId = i;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final boolean accessProfileEnabled() {
        return false;
    }

    public final void finalize() {
        Log.d("LocalBluetoothLeBroadcast", "finalize()");
        if (this.mServiceBroadcast != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(26, this.mServiceBroadcast);
                this.mServiceBroadcast = null;
            } catch (Throwable th) {
                Log.w("LocalBluetoothLeBroadcast", "Error cleaning up LeAudio proxy", th);
            }
        }
    }

    public List<BluetoothLeBroadcastMetadata> getAllBroadcastMetadata() {
        BluetoothLeBroadcast bluetoothLeBroadcast = this.mServiceBroadcast;
        if (bluetoothLeBroadcast == null) {
            Log.d("LocalBluetoothLeBroadcast", "The BluetoothLeBroadcast is null.");
            return Collections.EMPTY_LIST;
        }
        try {
            return bluetoothLeBroadcast.getAllBroadcastMetadata();
        } catch (Exception e) {
            Log.d("LocalBluetoothLeBroadcast", e.getMessage());
            return Collections.EMPTY_LIST;
        }
    }

    public String getAppSourceName() {
        return this.mAppSourceName;
    }

    public byte[] getBroadcastCode() {
        return this.mBroadcastCode;
    }

    public String getBroadcastName() {
        return this.mBroadcastName;
    }

    public List<BluetoothDevice> getConnectedDevices() {
        BluetoothLeBroadcast bluetoothLeBroadcast = this.mServiceBroadcast;
        return bluetoothLeBroadcast == null ? new ArrayList(0) : bluetoothLeBroadcast.getConnectedDevices();
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getConnectionPolicy(BluetoothDevice bluetoothDevice) {
        return 0;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getConnectionStatus(BluetoothDevice bluetoothDevice) {
        BluetoothLeBroadcast bluetoothLeBroadcast = this.mServiceBroadcast;
        if (bluetoothLeBroadcast == null) {
            return 0;
        }
        return bluetoothLeBroadcast.getConnectionState(bluetoothDevice);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getDrawableResource(BluetoothClass bluetoothClass) {
        return 0;
    }

    public boolean getImproveCompatibility() {
        return this.mImproveCompatibility;
    }

    public BluetoothLeBroadcastMetadata getLatestBluetoothLeBroadcastMetadata() {
        if (this.mServiceBroadcast == null) {
            Log.d("LocalBluetoothLeBroadcast", "The BluetoothLeBroadcast is null");
            return null;
        }
        BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata = this.mBluetoothLeBroadcastMetadata;
        if (bluetoothLeBroadcastMetadata == null || bluetoothLeBroadcastMetadata.getBroadcastId() != this.mBroadcastId) {
            Stream stream = this.mServiceBroadcast.getAllBroadcastMetadata().stream();
            LocalBluetoothLeBroadcast$$ExternalSyntheticLambda0 localBluetoothLeBroadcast$$ExternalSyntheticLambda0 = new LocalBluetoothLeBroadcast$$ExternalSyntheticLambda0();
            localBluetoothLeBroadcast$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mBluetoothLeBroadcastMetadata = (BluetoothLeBroadcastMetadata) stream.filter(localBluetoothLeBroadcast$$ExternalSyntheticLambda0).findFirst().orElse(null);
            Fragment$5$$ExternalSyntheticOutline0.m(this.mBroadcastId, "LocalBluetoothLeBroadcast", new StringBuilder("getLatestBluetoothLeBroadcastMetadata for broadcast id "));
        }
        return this.mBluetoothLeBroadcastMetadata;
    }

    public int getLatestBroadcastId() {
        return this.mBroadcastId;
    }

    public LocalBluetoothLeBroadcastMetadata getLocalBluetoothLeBroadcastMetaData() {
        BluetoothLeBroadcastMetadata latestBluetoothLeBroadcastMetadata = getLatestBluetoothLeBroadcastMetadata();
        if (latestBluetoothLeBroadcastMetadata != null) {
            return new LocalBluetoothLeBroadcastMetadata(latestBluetoothLeBroadcastMetadata);
        }
        Log.d("LocalBluetoothLeBroadcast", "The BluetoothLeBroadcastMetadata is null.");
        return null;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public int getOrdinal() {
        return 1;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public int getProfileId() {
        return 26;
    }

    public String getProgramInfo() {
        return this.mProgramInfo;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final boolean isEnabled(BluetoothDevice bluetoothDevice) {
        if (this.mServiceBroadcast == null) {
            return false;
        }
        return !r0.getAllBroadcastMetadata().isEmpty();
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final boolean isProfileReady() {
        return this.mIsBroadcastProfileReady;
    }

    public final void registerServiceCallBack(Executor executor, BluetoothLeBroadcast.Callback callback) {
        BluetoothLeBroadcast bluetoothLeBroadcast = this.mServiceBroadcast;
        if (bluetoothLeBroadcast == null) {
            Log.d("LocalBluetoothLeBroadcast", "registerServiceCallBack failed, proxy not attached.");
            this.mCachedBroadcastCallbackExecutorMap.putIfAbsent(callback, executor);
            return;
        }
        try {
            bluetoothLeBroadcast.registerCallback(executor, callback);
        } catch (IllegalArgumentException e) {
            Log.w("LocalBluetoothLeBroadcast", "registerServiceCallBack failed. " + e.getMessage());
        }
    }

    public final void setAppSourceName(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        String str2 = this.mAppSourceName;
        if (str2 != null && TextUtils.equals(str2, str)) {
            Log.d("LocalBluetoothLeBroadcast", "setAppSourceName: appSourceName is not changed");
            return;
        }
        this.mAppSourceName = str;
        this.mNewAppSourceName = "";
        if (z) {
            ContentResolver contentResolver = this.mContentResolver;
            if (contentResolver == null) {
                Log.d("LocalBluetoothLeBroadcast", "mContentResolver is null");
            } else {
                Settings.Secure.putString(contentResolver, "bluetooth_le_broadcast_app_source_name", str);
            }
        }
    }

    public final void setBroadcastCode(boolean z, byte[] bArr) {
        if (bArr == null) {
            Log.d("LocalBluetoothLeBroadcast", "setBroadcastCode: broadcastCode is null");
            return;
        }
        byte[] bArr2 = this.mBroadcastCode;
        if (bArr2 != null && Arrays.equals(bArr, bArr2)) {
            Log.d("LocalBluetoothLeBroadcast", "setBroadcastCode: broadcastCode is not changed");
            return;
        }
        this.mBroadcastCode = bArr;
        if (z) {
            ContentResolver contentResolver = this.mContentResolver;
            if (contentResolver == null) {
                Log.d("LocalBluetoothLeBroadcast", "mContentResolver is null");
            } else {
                Settings.Secure.putString(contentResolver, "bluetooth_le_broadcast_code", new String(bArr, StandardCharsets.UTF_8));
            }
        }
    }

    public final void setBroadcastName(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            Log.d("LocalBluetoothLeBroadcast", "setBroadcastName: broadcastName is null or empty");
            return;
        }
        String str2 = this.mBroadcastName;
        if (str2 != null && TextUtils.equals(str2, str)) {
            Log.d("LocalBluetoothLeBroadcast", "setBroadcastName: broadcastName is not changed");
            return;
        }
        Fragment$5$$ExternalSyntheticOutline0.m("setBroadcastName: ", str, "LocalBluetoothLeBroadcast");
        this.mBroadcastName = str;
        if (z) {
            ContentResolver contentResolver = this.mContentResolver;
            if (contentResolver == null) {
                Log.d("LocalBluetoothLeBroadcast", "mContentResolver is null");
            } else {
                Settings.Secure.putString(contentResolver, "bluetooth_le_broadcast_name", str);
            }
        }
    }

    public final void setImproveCompatibility(boolean z, boolean z2) {
        if (this.mImproveCompatibility == z) {
            Log.d("LocalBluetoothLeBroadcast", "setImproveCompatibility: improveCompatibility is not changed");
            return;
        }
        this.mImproveCompatibility = z;
        if (z2) {
            if (this.mContentResolver == null) {
                Log.d("LocalBluetoothLeBroadcast", "mContentResolver is null");
            } else {
                BluetoothUtils$$ExternalSyntheticOutline0.m("Set improveCompatibility to: ", "LocalBluetoothLeBroadcast", z);
                Settings.Secure.putString(this.mContentResolver, "bluetooth_le_broadcast_improve_compatibility", z ? "1" : "0");
            }
        }
    }

    public final void setProgramInfo(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            Log.d("LocalBluetoothLeBroadcast", "setProgramInfo: programInfo is null or empty");
            return;
        }
        String str2 = this.mProgramInfo;
        if (str2 != null && TextUtils.equals(str2, str)) {
            Log.d("LocalBluetoothLeBroadcast", "setProgramInfo: programInfo is not changed");
            return;
        }
        Fragment$5$$ExternalSyntheticOutline0.m("setProgramInfo: ", str, "LocalBluetoothLeBroadcast");
        this.mProgramInfo = str;
        if (z) {
            ContentResolver contentResolver = this.mContentResolver;
            if (contentResolver == null) {
                Log.d("LocalBluetoothLeBroadcast", "mContentResolver is null");
            } else {
                Settings.Secure.putString(contentResolver, "bluetooth_le_broadcast_program_info", str);
            }
        }
    }

    public final String toString() {
        return "LE_AUDIO_BROADCAST";
    }

    public final void unregisterServiceCallBack(BluetoothLeBroadcast.Callback callback) {
        this.mCachedBroadcastCallbackExecutorMap.remove(callback);
        BluetoothLeBroadcast bluetoothLeBroadcast = this.mServiceBroadcast;
        if (bluetoothLeBroadcast == null) {
            Log.d("LocalBluetoothLeBroadcast", "unregisterServiceCallBack failed, proxy not attached.");
            return;
        }
        try {
            bluetoothLeBroadcast.unregisterCallback(callback);
        } catch (IllegalArgumentException e) {
            Log.w("LocalBluetoothLeBroadcast", "unregisterServiceCallBack failed. " + e.getMessage());
        }
    }

    public final void updateBroadcastInfoFromBroadcastMetadata(BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
        if (bluetoothLeBroadcastMetadata == null) {
            Log.d("LocalBluetoothLeBroadcast", "The bluetoothLeBroadcastMetadata is null");
            return;
        }
        setBroadcastName(bluetoothLeBroadcastMetadata.getBroadcastName());
        setBroadcastCode(bluetoothLeBroadcastMetadata.getBroadcastCode());
        setLatestBroadcastId(bluetoothLeBroadcastMetadata.getBroadcastId());
        List subgroups = bluetoothLeBroadcastMetadata.getSubgroups();
        if (subgroups == null || subgroups.size() < 1) {
            Log.d("LocalBluetoothLeBroadcast", "The subgroup is not valid value");
        } else {
            setProgramInfo(((BluetoothLeBroadcastSubgroup) subgroups.get(0)).getContentMetadata().getProgramInfo());
            setAppSourceName(getAppSourceName(), true);
        }
    }

    public final void updateBroadcastInfoFromContentProvider() {
        ContentResolver contentResolver = this.mContentResolver;
        if (contentResolver == null) {
            Log.d("LocalBluetoothLeBroadcast", "updateBroadcastInfoFromContentProvider: mContentResolver is null");
            return;
        }
        String string = Settings.Secure.getString(contentResolver, "bluetooth_le_broadcast_name");
        if (string == null) {
            string = getDefaultValueOfBroadcastName();
        }
        setBroadcastName(string, false);
        String string2 = Settings.Secure.getString(this.mContentResolver, "bluetooth_le_broadcast_program_info");
        if (string2 != null) {
            string = string2;
        }
        setProgramInfo(string, false);
        String string3 = Settings.Secure.getString(this.mContentResolver, "bluetooth_le_broadcast_code");
        setBroadcastCode(false, string3 == null ? getDefaultValueOfBroadcastCode() : string3.getBytes(StandardCharsets.UTF_8));
        setAppSourceName(Settings.Secure.getString(this.mContentResolver, "bluetooth_le_broadcast_app_source_name"), false);
        String string4 = Settings.Secure.getString(this.mContentResolver, "bluetooth_le_broadcast_improve_compatibility");
        setImproveCompatibility(string4 == null ? false : string4.equals("1"), false);
    }

    public void setImproveCompatibility(boolean z) {
        setImproveCompatibility(z, true);
    }

    public void setBroadcastCode(byte[] bArr) {
        setBroadcastCode(true, bArr);
    }

    public void setBroadcastName(String str) {
        setBroadcastName(str, true);
    }

    public void setProgramInfo(String str) {
        setProgramInfo(str, true);
    }
}
