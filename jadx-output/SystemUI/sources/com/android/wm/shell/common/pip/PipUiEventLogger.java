package com.android.wm.shell.common.pip;

import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.oplus.flexibletask.utils.FlexibleUtils;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PipUiEventLogger {
    public static final Companion Companion = new Companion(null);
    private static final int INVALID_PACKAGE_UID = -1;
    private final PackageManager mPackageManager;
    private String mPackageName;
    private int mPackageUid = -1;
    private final UiEventLogger mUiEventLogger;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class PipUiEventEnum implements UiEventLogger.UiEventEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PipUiEventEnum[] $VALUES;
        private final int mId;
        public static final PipUiEventEnum PICTURE_IN_PICTURE_ENTER = new PipUiEventEnum("PICTURE_IN_PICTURE_ENTER", 0, 603);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_AUTO_ENTER = new PipUiEventEnum("PICTURE_IN_PICTURE_AUTO_ENTER", 1, 1313);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_ENTER_CONTENT_PIP = new PipUiEventEnum("PICTURE_IN_PICTURE_ENTER_CONTENT_PIP", 2, 1314);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_EXPAND_TO_FULLSCREEN = new PipUiEventEnum("PICTURE_IN_PICTURE_EXPAND_TO_FULLSCREEN", 3, FlexibleUtils.ZOOM_TO_CANVAS_STATE_CANVAS_TWO_BIG_UP);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_TAP_TO_REMOVE = new PipUiEventEnum("PICTURE_IN_PICTURE_TAP_TO_REMOVE", 4, FlexibleUtils.ZOOM_TO_CANVAS_SATE_CANVAS_TWO_BIG_DOWN);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_DRAG_TO_REMOVE = new PipUiEventEnum("PICTURE_IN_PICTURE_DRAG_TO_REMOVE", 5, FlexibleUtils.ZOOM_TO_CANVAS_STATE_CANVAS_TWO_BIG_LEFT);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_SHOW_MENU = new PipUiEventEnum("PICTURE_IN_PICTURE_SHOW_MENU", 6, FlexibleUtils.ZOOM_TO_CANVAS_STATE_CANVAS_TWO_BIG_RIGHT);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_HIDE_MENU = new PipUiEventEnum("PICTURE_IN_PICTURE_HIDE_MENU", 7, 608);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_CHANGE_ASPECT_RATIO = new PipUiEventEnum("PICTURE_IN_PICTURE_CHANGE_ASPECT_RATIO", 8, 609);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_RESIZE = new PipUiEventEnum("PICTURE_IN_PICTURE_RESIZE", 9, FlexibleUtils.ZOOM_TO_CANVAS_STATE_CANVAS_TWO_LINE_VERTICAL);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_STASH_UNSTASHED = new PipUiEventEnum("PICTURE_IN_PICTURE_STASH_UNSTASHED", 10, 709);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_STASH_LEFT = new PipUiEventEnum("PICTURE_IN_PICTURE_STASH_LEFT", 11, 710);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_STASH_RIGHT = new PipUiEventEnum("PICTURE_IN_PICTURE_STASH_RIGHT", 12, 711);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_SHOW_SETTINGS = new PipUiEventEnum("PICTURE_IN_PICTURE_SHOW_SETTINGS", 13, 933);
        public static final PipUiEventEnum PICTURE_IN_PICTURE_CUSTOM_CLOSE = new PipUiEventEnum("PICTURE_IN_PICTURE_CUSTOM_CLOSE", 14, 1058);

        private static final /* synthetic */ PipUiEventEnum[] $values() {
            return new PipUiEventEnum[]{PICTURE_IN_PICTURE_ENTER, PICTURE_IN_PICTURE_AUTO_ENTER, PICTURE_IN_PICTURE_ENTER_CONTENT_PIP, PICTURE_IN_PICTURE_EXPAND_TO_FULLSCREEN, PICTURE_IN_PICTURE_TAP_TO_REMOVE, PICTURE_IN_PICTURE_DRAG_TO_REMOVE, PICTURE_IN_PICTURE_SHOW_MENU, PICTURE_IN_PICTURE_HIDE_MENU, PICTURE_IN_PICTURE_CHANGE_ASPECT_RATIO, PICTURE_IN_PICTURE_RESIZE, PICTURE_IN_PICTURE_STASH_UNSTASHED, PICTURE_IN_PICTURE_STASH_LEFT, PICTURE_IN_PICTURE_STASH_RIGHT, PICTURE_IN_PICTURE_SHOW_SETTINGS, PICTURE_IN_PICTURE_CUSTOM_CLOSE};
        }

        static {
            PipUiEventEnum[] pipUiEventEnumArr$values = $values();
            $VALUES = pipUiEventEnumArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(pipUiEventEnumArr$values);
        }

        private PipUiEventEnum(String str, int i, int i2) {
            this.mId = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static PipUiEventEnum valueOf(String str) {
            return (PipUiEventEnum) Enum.valueOf(PipUiEventEnum.class, str);
        }

        public static PipUiEventEnum[] values() {
            return (PipUiEventEnum[]) $VALUES.clone();
        }

        public int getId() {
            return this.mId;
        }
    }

    public PipUiEventLogger(UiEventLogger uiEventLogger, PackageManager packageManager) {
        this.mUiEventLogger = uiEventLogger;
        this.mPackageManager = packageManager;
    }

    private final int getUid(String str, int i) {
        try {
            return this.mPackageManager.getApplicationInfoAsUser(str, 0, i).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    public final void log(PipUiEventEnum pipUiEventEnum) {
        if (this.mPackageName == null || this.mPackageUid == -1) {
            return;
        }
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, "UiEvent(%s) sent for %s", new Object[]{pipUiEventEnum != null ? pipUiEventEnum.name() : null, this.mPackageName});
        UiEventLogger uiEventLogger = this.mUiEventLogger;
        pipUiEventEnum.getClass();
        uiEventLogger.log(pipUiEventEnum, this.mPackageUid, this.mPackageName);
    }

    public final void setTaskInfo(TaskInfo taskInfo) {
        if ((taskInfo != null ? taskInfo.topActivity : null) == null) {
            this.mPackageName = null;
            this.mPackageUid = -1;
            return;
        }
        ComponentName componentName = taskInfo.topActivity;
        componentName.getClass();
        String packageName = componentName.getPackageName();
        this.mPackageName = packageName;
        packageName.getClass();
        this.mPackageUid = getUid(packageName, taskInfo.userId);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
