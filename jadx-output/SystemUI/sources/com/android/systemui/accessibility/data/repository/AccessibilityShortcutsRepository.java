package com.android.systemui.accessibility.data.repository;

import android.accessibilityservice.AccessibilityServiceInfo;
import com.android.internal.accessibility.util.TtsPrompt;
import com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AccessibilityShortcutsRepository {
    TtsPrompt createTtsPromptForText(CharSequence charSequence);

    void enableShortcutsForTargets(boolean z, int i, Set<String> set);

    Flow getAccessibilityButtonTargetComponent();

    AccessibilityServiceInfo getAccessibilityServiceInfo(AccessibilityTargetModel accessibilityTargetModel);

    Flow getAllAccessibilityTargets(int i);

    List<AccessibilityTargetModel> getAllAccessibilityTargetsInfo(int i);

    List<String> getHsuExcludedTargets();

    Object getKeyGestureConfirmInfo(int i, int i2, int i3, String str, int i4, Continuation continuation);

    List<String> getKeyguardExcludedTargets();

    Flow getSelectedAccessibilityTargets(int i);

    List<AccessibilityTargetModel> getSelectedAccessibilityTargetsInfo(int i);

    boolean isServiceWarningRequired(AccessibilityTargetModel accessibilityTargetModel);

    void performAccessibilityShortcut(int i, int i2, String str);

    Object setAccessibilityButtonTargetComponent(String str, Continuation continuation);
}
