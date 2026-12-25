package com.android.systemui.util;

import android.content.Context;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationJankUtils {
    public static final NotificationJankUtils INSTANCE = new NotificationJankUtils();
    public static boolean clickFlag = false;
    public static int clickScene = -1;
    public static boolean expand;
    public static boolean groupExpand;
    public static boolean isGroupScene;
    public static boolean singleExpandFlag;

    public static final void gfxClickSceneJudgeBegin(Context context, int i) {
        if (clickFlag) {
            if (clickScene != i) {
                clickScene = i;
            }
            JankUtils.callGcSupression(800);
            if (i == 0) {
                JankUtils.gfxSceneBegin(context, 32, JankUtils.LOCK_SCREEN_NF_OPEN, 0L, 4L, false);
            } else if (i == 1) {
                JankUtils.gfxSceneBegin(context, 30, JankUtils.BANNER_NF_OPEN, 0L, 4L, false);
            } else {
                if (i != 2) {
                    return;
                }
                JankUtils.gfxSceneBegin(context, 31, JankUtils.PANEL_NF_OPEN, 0L, 4L, false);
            }
        }
    }

    public static final void gfxClickSceneJudgeEnd(Context context) {
        int i = clickScene;
        if (i == 0) {
            JankUtils.gfxSceneEnd(context, 32);
        } else if (i == 1) {
            JankUtils.gfxSceneEnd(context, 30);
        } else if (i == 2) {
            JankUtils.gfxSceneEnd(context, 31);
        }
        clickScene = -1;
        clickFlag = false;
    }

    public static final void gfxExpandBegin(Context context, boolean z) {
        if (isGroupScene) {
            return;
        }
        singleExpandFlag = true;
        expand = z;
        JankUtils.callGcSupression(800);
        if (expand) {
            JankUtils.gfxSceneBegin(context, 45, JankUtils.NF_EXPAND, 0L, 4L, false);
        } else {
            JankUtils.gfxSceneBegin(context, 46, JankUtils.NF_FOLD, 0L, 4L, true);
        }
    }

    public static final void gfxExpandEnd(Context context) {
        if (!isGroupScene && singleExpandFlag) {
            if (expand) {
                JankUtils.gfxSceneEnd(context, 45);
            } else {
                JankUtils.gfxSceneEnd(context, 46);
            }
        }
        singleExpandFlag = false;
    }

    public static final void gfxGroupExpandBegin(Context context, boolean z) {
        if (isGroupScene) {
            gfxGroupExpandEnd(context);
        }
        isGroupScene = true;
        groupExpand = z;
        JankUtils.callGcSupression(800);
        if (groupExpand) {
            JankUtils.gfxSceneBegin(context, 43, JankUtils.NFG_EXPAND, 0L, 4L, false);
        } else {
            JankUtils.gfxSceneBegin(context, 44, JankUtils.NFG_FOLD, 0L, 4L, false);
        }
    }

    public static final void gfxGroupExpandEnd(Context context) {
        if (isGroupScene) {
            if (groupExpand) {
                JankUtils.gfxSceneEnd(context, 43);
            } else {
                JankUtils.gfxSceneEnd(context, 44);
            }
            isGroupScene = false;
        }
    }

    public static final void latencyClickSceneJudgeBegin(Context context, int i) {
        if (clickScene != i) {
            clickScene = i;
        }
        if (i == 1) {
            JankUtils.latencySceneBegin(context, 401, JankUtils.BANNER_NF_OPEN_L1, 1000L);
        } else {
            if (i != 2) {
                return;
            }
            JankUtils.latencySceneBegin(context, HierarchySnapshot.CHANGED_PIP_PARAMS, JankUtils.PANEL_NF_OPEN_L1, 1000L);
        }
    }

    public static final void latencyClickSceneJudgeEnd(Context context) {
        int i = clickScene;
        if (i == 1) {
            JankUtils.latencySceneEnd(context, 401);
        } else if (i == 2) {
            JankUtils.latencySceneEnd(context, HierarchySnapshot.CHANGED_PIP_PARAMS);
        }
        clickScene = -1;
    }

    public final boolean getClickFlag() {
        return clickFlag;
    }

    public final int getClickScene() {
        return clickScene;
    }

    public final boolean getExpand() {
        return expand;
    }

    public final boolean getGroupExpand() {
        return groupExpand;
    }

    public final boolean getSingleExpandFlag() {
        return singleExpandFlag;
    }

    public final void setClickFlag(boolean z) {
        clickFlag = z;
    }

    public final void setClickScene(int i) {
        clickScene = i;
    }

    public final void setExpand(boolean z) {
        expand = z;
    }

    public final void setGroupExpand(boolean z) {
        groupExpand = z;
    }

    public final void setGroupScene(boolean z) {
        isGroupScene = z;
    }

    public final void setSingleExpandFlag(boolean z) {
        singleExpandFlag = z;
    }
}
