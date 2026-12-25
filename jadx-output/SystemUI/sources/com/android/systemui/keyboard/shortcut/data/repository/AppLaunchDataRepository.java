package com.android.systemui.keyboard.shortcut.data.repository;

import android.hardware.input.AppLaunchData;
import android.hardware.input.InputGestureData;
import android.hardware.input.InputManager;
import android.util.Log;
import android.view.InputDevice;
import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AppLaunchDataRepository {
    private static final Companion Companion = new Companion();
    private static final String TAG = "AppLaunchDataRepository";
    private final CoroutineScope backgroundScope;
    private final InputManager inputManager;
    private final ShortcutCategoriesUtils shortcutCategoriesUtils;
    private final StateFlow shortcutCommandToAppLaunchDataMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AppLaunchDataRepository(InputManager inputManager, CoroutineScope coroutineScope, ShortcutCategoriesUtils shortcutCategoriesUtils, ShortcutHelperInputDeviceRepository shortcutHelperInputDeviceRepository) {
        this.inputManager = inputManager;
        this.backgroundScope = coroutineScope;
        this.shortcutCategoriesUtils = shortcutCategoriesUtils;
        StateFlow activeInputDevice = shortcutHelperInputDeviceRepository.getActiveInputDevice();
        AppLaunchDataRepository$special$$inlined$map$1 appLaunchDataRepository$special$$inlined$map$1 = new AppLaunchDataRepository$special$$inlined$map$1();
        appLaunchDataRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = activeInputDevice;
        appLaunchDataRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.shortcutCommandToAppLaunchDataMap = FlowKt.stateIn(appLaunchDataRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.getEagerly(), MapsKt__MapsKt.emptyMap());
    }

    public static final Map access$buildCommandToAppLaunchDataMap(AppLaunchDataRepository appLaunchDataRepository, InputDevice inputDevice) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<InputGestureData> appLaunchBookmarks = appLaunchDataRepository.inputManager.getAppLaunchBookmarks();
        appLaunchBookmarks.getClass();
        for (InputGestureData inputGestureData : appLaunchBookmarks) {
            ShortcutCommand shortcutCommand = appLaunchDataRepository.shortcutCategoriesUtils.toShortcutCommand(appLaunchDataRepository.inputManager.getKeyGlyphMap(inputDevice.getId()), inputDevice.getKeyCharacterMap(), (InputGestureData.KeyTrigger) inputGestureData.getTrigger());
            if (shortcutCommand != null) {
                ShortcutCommandKey shortcutCommandKey = new ShortcutCommandKey(shortcutCommand);
                AppLaunchData appLaunchData = inputGestureData.getAction().appLaunchData();
                appLaunchData.getClass();
                linkedHashMap.put(shortcutCommandKey, appLaunchData);
            } else {
                Log.w(TAG, "could not get Shortcut Command. inputGesture: " + inputGestureData);
            }
        }
        return linkedHashMap;
    }

    public final AppLaunchData getAppLaunchDataForShortcutWithCommand(ShortcutCommand shortcutCommand) {
        return (AppLaunchData) ((Map) this.shortcutCommandToAppLaunchDataMap.getValue()).get(new ShortcutCommandKey(shortcutCommand));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ShortcutCommandKey {
        private final List<ShortcutKey> keys;

        public ShortcutCommandKey(ShortcutCommand shortcutCommand) {
            this((List<? extends ShortcutKey>) CollectionsKt___CollectionsKt.sortedWith(shortcutCommand.getKeys(), new AppLaunchDataRepository$ShortcutCommandKey$special$$inlined$sortedBy$1()));
        }

        public final List<ShortcutKey> component1() {
            return this.keys;
        }

        public final ShortcutCommandKey copy(List<? extends ShortcutKey> list) {
            return new ShortcutCommandKey(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ShortcutCommandKey) && Intrinsics.areEqual(this.keys, ((ShortcutCommandKey) obj).keys);
        }

        public final List<ShortcutKey> getKeys() {
            return this.keys;
        }

        public final int hashCode() {
            return this.keys.hashCode();
        }

        public String toString() {
            return MessageTemplateData$$ExternalSyntheticOutline0.m("ShortcutCommandKey(keys=", this.keys, ")");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ShortcutCommandKey(List<? extends ShortcutKey> list) {
            this.keys = list;
        }
    }
}
