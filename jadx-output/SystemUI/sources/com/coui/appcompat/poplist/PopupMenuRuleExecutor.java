package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import com.coui.appcompat.log.COUILog;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PopupMenuRuleExecutor {
    public StringBuilder mConfigRulesRecord;
    public AnonymousClass2 mPopupMenuConfigRuleExecutor;
    public AnonymousClass1 mPopupMenuControlRuleExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.PopupMenuRuleExecutor$1, reason: invalid class name */
    public final class AnonymousClass1 {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.PopupMenuRuleExecutor$2, reason: invalid class name */
    public final class AnonymousClass2 {
        public /* synthetic */ PopupMenuRuleExecutor this$0;
    }

    public static Rect getOutsetsRect(Rect rect, Rect rect2) {
        return new Rect(rect.left - rect2.left, rect.top - rect2.top, rect.right + rect2.right, rect.bottom + rect2.bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void execute$1(PopupMenuRule popupMenuRule, PopupMenuDomain popupMenuDomain) {
        if (popupMenuRule instanceof PopupMenuControlRule) {
            this.mPopupMenuControlRuleExecutor.getClass();
            ((PopupMenuControlRule) popupMenuRule).operation(popupMenuDomain);
            return;
        }
        if (popupMenuRule instanceof PopupMenuConfigRule) {
            AnonymousClass2 anonymousClass2 = this.mPopupMenuConfigRuleExecutor;
            PopupMenuConfigRule popupMenuConfigRule = (PopupMenuConfigRule) popupMenuRule;
            anonymousClass2.getClass();
            PopupMenuRuleExecutor popupMenuRuleExecutor = anonymousClass2.this$0;
            if (!popupMenuConfigRule.getPopupMenuRuleEnabled()) {
                COUILog.i("PopupMenuRuleExecutor", "Skip disabled rule " + popupMenuConfigRule);
                return;
            }
            if (popupMenuRuleExecutor.mConfigRulesRecord == null) {
                popupMenuRuleExecutor.mConfigRulesRecord = new StringBuilder();
            }
            int type = popupMenuConfigRule.getType();
            if (type == 0) {
                popupMenuRuleExecutor.mConfigRulesRecord.append("#TYPE_WINDOW: display frame: ");
                popupMenuRuleExecutor.mConfigRulesRecord.append(popupMenuConfigRule.getDisplayFrame());
                popupMenuRuleExecutor.mConfigRulesRecord.append(" rule: ");
                popupMenuRuleExecutor.mConfigRulesRecord.append(popupMenuConfigRule);
                if (popupMenuConfigRule instanceof View) {
                    popupMenuRuleExecutor.mConfigRulesRecord.append(" parent: ");
                    popupMenuRuleExecutor.mConfigRulesRecord.append(((View) popupMenuConfigRule).getParent());
                }
                popupMenuRuleExecutor.mConfigRulesRecord.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
            } else if (type == 1) {
                popupMenuRuleExecutor.mConfigRulesRecord.append("#TYPE_ANCHOR: display frame: ");
                popupMenuRuleExecutor.mConfigRulesRecord.append(popupMenuConfigRule.getDisplayFrame());
                popupMenuRuleExecutor.mConfigRulesRecord.append(" outsets: ");
                popupMenuRuleExecutor.mConfigRulesRecord.append(popupMenuConfigRule.getOutsets());
                popupMenuRuleExecutor.mConfigRulesRecord.append(" rule: ");
                popupMenuRuleExecutor.mConfigRulesRecord.append(popupMenuConfigRule);
                if (popupMenuConfigRule instanceof View) {
                    popupMenuRuleExecutor.mConfigRulesRecord.append(" parent: ");
                    popupMenuRuleExecutor.mConfigRulesRecord.append(((View) popupMenuConfigRule).getParent());
                }
                popupMenuRuleExecutor.mConfigRulesRecord.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
            } else if (type == 2) {
                Rect outsetsRect = getOutsetsRect(popupMenuConfigRule.getDisplayFrame(), popupMenuConfigRule.getOutsets());
                int barrierDirection = popupMenuConfigRule.getBarrierDirection();
                if (barrierDirection == -1) {
                    popupMenuRuleExecutor.mConfigRulesRecord.append("#BARRIER_GONE:");
                } else if (barrierDirection == 0) {
                    popupMenuRuleExecutor.mConfigRulesRecord.append("#BARRIER_FROM_LEFT:");
                } else if (barrierDirection == 1) {
                    popupMenuRuleExecutor.mConfigRulesRecord.append("#BARRIER_FROM_TOP:");
                } else if (barrierDirection == 2) {
                    popupMenuRuleExecutor.mConfigRulesRecord.append("#BARRIER_FROM_RIGHT:");
                } else if (barrierDirection == 3) {
                    popupMenuRuleExecutor.mConfigRulesRecord.append("#BARRIER_FROM_BOTTOM:");
                } else if (barrierDirection == 4) {
                    popupMenuRuleExecutor.mConfigRulesRecord.append("#BARRIER_WINDOW:");
                }
                popupMenuRuleExecutor.mConfigRulesRecord.append("vertical rule enabled:");
                popupMenuRuleExecutor.mConfigRulesRecord.append(popupMenuConfigRule.getPopupMenuVerticalRuleEnabled());
                popupMenuRuleExecutor.mConfigRulesRecord.append(" old domain window barrier:");
                popupMenuRuleExecutor.mConfigRulesRecord.append(popupMenuDomain.mWindowBarriers);
                popupMenuRuleExecutor.mConfigRulesRecord.append(" barrier:");
                popupMenuRuleExecutor.mConfigRulesRecord.append(outsetsRect);
                popupMenuRuleExecutor.mConfigRulesRecord.append(" domain window:");
                popupMenuRuleExecutor.mConfigRulesRecord.append(popupMenuDomain.mWindow);
                popupMenuRuleExecutor.mConfigRulesRecord.append(" rule: ");
                popupMenuRuleExecutor.mConfigRulesRecord.append(popupMenuConfigRule);
                if (popupMenuConfigRule instanceof View) {
                    popupMenuRuleExecutor.mConfigRulesRecord.append(" parent: ");
                    popupMenuRuleExecutor.mConfigRulesRecord.append(((View) popupMenuConfigRule).getParent());
                }
                popupMenuRuleExecutor.mConfigRulesRecord.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
            } else if (type == 3) {
                popupMenuRuleExecutor.mConfigRulesRecord.append("#TYPE_SUBMENU_ANCHOR: display frame: ");
                popupMenuRuleExecutor.mConfigRulesRecord.append(popupMenuConfigRule.getDisplayFrame());
                popupMenuRuleExecutor.mConfigRulesRecord.append(" rule: ");
                popupMenuRuleExecutor.mConfigRulesRecord.append(popupMenuConfigRule);
                if (popupMenuConfigRule instanceof View) {
                    popupMenuRuleExecutor.mConfigRulesRecord.append(" parent: ");
                    popupMenuRuleExecutor.mConfigRulesRecord.append(((View) popupMenuConfigRule).getParent());
                }
                popupMenuRuleExecutor.mConfigRulesRecord.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
            }
            int type2 = popupMenuConfigRule.getType();
            if (type2 == 0) {
                popupMenuDomain.mWindow.set(popupMenuConfigRule.getDisplayFrame());
                return;
            }
            if (type2 == 1) {
                popupMenuDomain.mAnchor.set(popupMenuConfigRule.getDisplayFrame());
                popupMenuDomain.mAnchorOutsets.set(popupMenuConfigRule.getOutsets());
                return;
            }
            if (type2 != 2) {
                if (type2 != 3) {
                    return;
                }
                popupMenuDomain.mSubMenuAnchor.set(popupMenuConfigRule.getDisplayFrame());
                return;
            }
            Rect outsetsRect2 = getOutsetsRect(popupMenuConfigRule.getDisplayFrame(), popupMenuConfigRule.getOutsets());
            if (outsetsRect2.left < 0) {
                Log.e("PopupMenuRuleExecutor", "barrier left < 0 !!");
                outsetsRect2.left = 0;
            }
            if (outsetsRect2.top < 0) {
                Log.e("PopupMenuRuleExecutor", "barrier top < 0 !!");
                outsetsRect2.top = 0;
            }
            if (outsetsRect2.right < 0) {
                Log.e("PopupMenuRuleExecutor", "barrier right < 0 !!");
                outsetsRect2.right = 0;
            }
            if (outsetsRect2.bottom < 0) {
                Log.e("PopupMenuRuleExecutor", "barrier bottom < 0 !!");
                outsetsRect2.bottom = 0;
            }
            boolean popupMenuVerticalRuleEnabled = popupMenuConfigRule.getPopupMenuVerticalRuleEnabled();
            int barrierDirection2 = popupMenuConfigRule.getBarrierDirection();
            if (barrierDirection2 == 0) {
                Rect rect = popupMenuDomain.mWindowBarriers;
                rect.left = Math.max(rect.left, outsetsRect2.right - popupMenuDomain.mWindow.left);
                return;
            }
            if (barrierDirection2 == 1) {
                if (popupMenuVerticalRuleEnabled) {
                    Rect rect2 = popupMenuDomain.mWindowBarriers;
                    rect2.top = Math.max(rect2.top, outsetsRect2.bottom - popupMenuDomain.mWindow.top);
                    return;
                }
                return;
            }
            if (barrierDirection2 == 2) {
                Rect rect3 = popupMenuDomain.mWindowBarriers;
                rect3.right = Math.max(rect3.right, popupMenuDomain.mWindow.right - outsetsRect2.left);
                return;
            }
            if (barrierDirection2 == 3) {
                if (popupMenuVerticalRuleEnabled) {
                    Rect rect4 = popupMenuDomain.mWindowBarriers;
                    rect4.bottom = Math.max(rect4.bottom, popupMenuDomain.mWindow.bottom - outsetsRect2.top);
                    return;
                }
                return;
            }
            if (barrierDirection2 != 4) {
                return;
            }
            Rect rect5 = popupMenuDomain.mWindowBarriers;
            rect5.left = Math.max(rect5.left, outsetsRect2.left - popupMenuDomain.mWindow.left);
            Rect rect6 = popupMenuDomain.mWindowBarriers;
            rect6.right = Math.max(rect6.right, popupMenuDomain.mWindow.right - outsetsRect2.right);
            if (popupMenuVerticalRuleEnabled) {
                Rect rect7 = popupMenuDomain.mWindowBarriers;
                rect7.top = Math.max(rect7.top, outsetsRect2.top - popupMenuDomain.mWindow.top);
                Rect rect8 = popupMenuDomain.mWindowBarriers;
                rect8.bottom = Math.max(rect8.bottom, popupMenuDomain.mWindow.bottom - outsetsRect2.bottom);
            }
        }
    }
}
