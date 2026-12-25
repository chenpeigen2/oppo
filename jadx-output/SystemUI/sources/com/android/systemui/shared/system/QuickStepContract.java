package com.android.systemui.shared.system;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.StringJoiner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class QuickStepContract {
    public static final /* synthetic */ int $r8$clinit = 0;

    static {
        Resources.getSystem().getString(R.string.config_systemUi);
    }

    public static void addInterface(IInterface iInterface, Bundle bundle) {
        IBinder iBinderAsBinder;
        if (iInterface == null || (iBinderAsBinder = iInterface.asBinder()) == null) {
            return;
        }
        try {
            bundle.putIBinder(iBinderAsBinder.getInterfaceDescriptor(), iBinderAsBinder);
        } catch (RemoteException e) {
            Log.d("QuickStepContract", "Invalid interface description " + iBinderAsBinder, e);
        }
    }

    public static String getSystemUiStateString(long j) {
        StringJoiner stringJoiner = new StringJoiner("|");
        if ((1 & j) != 0) {
            stringJoiner.add("screen_pinned");
        }
        if ((128 & j) != 0) {
            stringJoiner.add("overview_disabled");
        }
        if ((256 & j) != 0) {
            stringJoiner.add("home_disabled");
        }
        if ((1024 & j) != 0) {
            stringJoiner.add("search_disabled");
        }
        if ((2 & j) != 0) {
            stringJoiner.add("navbar_hidden");
        }
        if ((4 & j) != 0) {
            stringJoiner.add("notif_expanded");
        }
        if ((2048 & j) != 0) {
            stringJoiner.add("qs_visible");
        }
        if ((64 & j) != 0) {
            stringJoiner.add("keygrd_visible");
        }
        if ((512 & j) != 0) {
            stringJoiner.add("keygrd_occluded");
        }
        if ((8 & j) != 0) {
            stringJoiner.add("bouncer_visible");
        }
        if ((32768 & j) != 0) {
            stringJoiner.add("dialog_showing");
        }
        if ((16 & j) != 0) {
            stringJoiner.add("a11y_click");
        }
        if ((32 & j) != 0) {
            stringJoiner.add("a11y_long_click");
        }
        if ((4096 & j) != 0) {
            stringJoiner.add("disable_gesture_split_invocation");
        }
        if ((8192 & j) != 0) {
            stringJoiner.add("asst_gesture_constrain");
        }
        if ((16384 & j) != 0) {
            stringJoiner.add("bubbles_expanded");
        }
        if ((65536 & j) != 0) {
            stringJoiner.add("one_handed_active");
        }
        if ((131072 & j) != 0) {
            stringJoiner.add("allow_gesture");
        }
        if ((262144 & j) != 0) {
            stringJoiner.add("ime_visible");
        }
        if ((524288 & j) != 0) {
            stringJoiner.add("magnification_overlap");
        }
        if ((1048576 & j) != 0) {
            stringJoiner.add("ime_switcher_button_visible");
        }
        if ((2097152 & j) != 0) {
            stringJoiner.add("device_dozing");
        }
        if ((4194304 & j) != 0) {
            stringJoiner.add("back_disabled");
        }
        if ((8388608 & j) != 0) {
            stringJoiner.add("bubbles_mange_menu_expanded");
        }
        if ((33554432 & j) != 0) {
            stringJoiner.add("vis_win_showing");
        }
        if ((67108864 & j) != 0) {
            stringJoiner.add("freeform_active_in_desktop_mode");
        }
        if ((134217728 & j) != 0) {
            stringJoiner.add("device_dreaming");
        }
        if ((536870912 & j) != 0) {
            stringJoiner.add("wakefulness_transition");
        }
        if ((268435456 & j) != 0) {
            stringJoiner.add("awake");
        }
        if ((1073741824 & j) != 0) {
            stringJoiner.add("notif_visible");
        }
        if ((2147483648L & j) != 0) {
            stringJoiner.add("keygrd_going_away");
        }
        if ((4294967296L & j) != 0) {
            stringJoiner.add("shortcut_helper_showing");
        }
        if ((8589934592L & j) != 0) {
            stringJoiner.add("touchpad_gestures_disabled");
        }
        if ((17179869184L & j) != 0) {
            stringJoiner.add("disable_gesture_pip_animating");
        }
        if ((34359738368L & j) != 0) {
            stringJoiner.add("communal_hub_showing");
        }
        if ((2199023255552L & j) != 0) {
            stringJoiner.add("volume_panel_expanded");
        }
        if ((4398046511104L & j) != 0) {
            stringJoiner.add("keyguard_immersive_showing");
        }
        if ((68719476736L & j) != 0) {
            stringJoiner.add("back_dismiss_ime");
        }
        if ((137438953472L & j) != 0) {
            stringJoiner.add("hasNavigationBar=false");
        }
        if ((j & 274877906944L) != 0) {
            stringJoiner.add("dual_shade_enabled");
        }
        return stringJoiner.toString();
    }

    public static boolean isGesturalMode(int i) {
        return i == 2;
    }
}
