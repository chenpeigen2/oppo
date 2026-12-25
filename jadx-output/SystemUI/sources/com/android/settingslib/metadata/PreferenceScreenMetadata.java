package com.android.settingslib.metadata;

import android.content.Intent;
import android.os.Bundle;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PreferenceScreenMetadata extends PreferenceMetadata {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String EXTRA_FRAGMENT_ARG_KEY = ":settings:fragment_args_key";
    public static final String EXTRA_ITEMIZATION = "itemization";
    public static final String EXTRA_LAUNCH_SCREEN = "launch_screen_extra";
    public static final String EXTRA_SCREEN_ARGS = "screen_args";
    public static final String EXTRA_SCREEN_KEY = "screen_key";
    public static final String LAUNCH_SETTINGS_PAGES_ACTION = "com.android.settings.action.LAUNCH_SETTINGS_PAGES";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String EXTRA_FRAGMENT_ARG_KEY = ":settings:fragment_args_key";
        public static final String EXTRA_ITEMIZATION = "itemization";
        public static final String EXTRA_LAUNCH_SCREEN = "launch_screen_extra";
        public static final String EXTRA_SCREEN_ARGS = "screen_args";
        public static final String EXTRA_SCREEN_KEY = "screen_key";
        public static final String LAUNCH_SETTINGS_PAGES_ACTION = "com.android.settings.action.LAUNCH_SETTINGS_PAGES";
    }

    @Deprecated
    static /* synthetic */ void getArguments$annotations() {
    }

    Bundle getArguments();

    ValidatedKeyParameters getKeyParameters();

    Intent getLaunchIntent();

    int getScreenTitle();

    /* renamed from: getScreenTitle, reason: collision with other method in class */
    CharSequence m5368getScreenTitle();
}
