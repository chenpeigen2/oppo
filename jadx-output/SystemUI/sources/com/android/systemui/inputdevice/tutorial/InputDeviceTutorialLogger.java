package com.android.systemui.inputdevice.tutorial;

import com.android.systemui.inputdevice.tutorial.data.repository.DeviceType;
import com.android.systemui.inputdevice.tutorial.domain.interactor.ConnectionState;
import com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor;
import com.android.systemui.inputdevice.tutorial.ui.viewmodel.Screen;
import com.android.systemui.log.ConstantStringsLogger;
import com.android.systemui.log.ConstantStringsLoggerImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InputDeviceTutorialLogger implements ConstantStringsLogger {
    public final /* synthetic */ ConstantStringsLoggerImpl $$delegate_0;
    private final LogBuffer buffer;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class TutorialContext {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TutorialContext[] $VALUES;
        public static final TutorialContext KEYBOARD_TOUCHPAD_TUTORIAL;
        public static final TutorialContext TOUCHPAD_TUTORIAL;
        private final String string;

        static {
            TutorialContext tutorialContext = new TutorialContext("KEYBOARD_TOUCHPAD_TUTORIAL", 0, "keyboard touchpad tutorial");
            KEYBOARD_TOUCHPAD_TUTORIAL = tutorialContext;
            TutorialContext tutorialContext2 = new TutorialContext("TOUCHPAD_TUTORIAL", 1, "touchpad tutorial");
            TOUCHPAD_TUTORIAL = tutorialContext2;
            TutorialContext[] tutorialContextArr = {tutorialContext, tutorialContext2};
            $VALUES = tutorialContextArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tutorialContextArr);
        }

        public TutorialContext(String str, int i, String str2) {
            this.string = str2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TutorialContext valueOf(String str) {
            return (TutorialContext) Enum.valueOf(TutorialContext.class, str);
        }

        public static TutorialContext[] values() {
            return (TutorialContext[]) $VALUES.clone();
        }

        public final String getString() {
            return this.string;
        }
    }

    public InputDeviceTutorialLogger(LogBuffer logBuffer) {
        this.$$delegate_0 = new ConstantStringsLoggerImpl(logBuffer, "InputDeviceTutorial");
        this.buffer = logBuffer;
    }

    @Override // com.android.systemui.log.ConstantStringsLogger
    public void d(String str) {
        this.$$delegate_0.d(str);
    }

    @Override // com.android.systemui.log.ConstantStringsLogger
    public void e(String str) {
        this.$$delegate_0.e(str);
    }

    public final void logCloseTutorial(TutorialContext tutorialContext) {
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(6);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", logLevel, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(tutorialContext.getString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logDeviceFirstConnection(DeviceType deviceType) {
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(4);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", logLevel, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(deviceType.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logGoingBack(Screen screen) {
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(7);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", logLevel, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(screen.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logGoingToScreen(com.android.systemui.touchpad.tutorial.ui.viewmodel.Screen screen, TutorialContext tutorialContext) {
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(0);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", logLevel, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(screen.toString());
        logMessageObtain.setStr2(tutorialContext.getString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logMovingBetweenScreens(Screen screen, Screen screen2) {
        String string;
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(5);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", logLevel, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        if (screen == null || (string = screen.toString()) == null) {
            string = "NO_SCREEN";
        }
        logMessageObtain.setStr1(string);
        logMessageObtain.setStr2(screen2.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logNewConnectionState(ConnectionState connectionState) {
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(1);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", logLevel, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(connectionState.getTouchpadConnected());
        logMessageObtain.setBool2(connectionState.getKeyboardConnected());
        logBuffer.commit(logMessageObtain);
    }

    public final void logNextScreen(Screen screen) {
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(9);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", logLevel, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(screen.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logNextScreenMissingHardware(Screen screen) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.WARNING;
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", logLevel, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(screen.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logOpenTutorial(TutorialContext tutorialContext) {
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(3);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", logLevel, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(tutorialContext.getString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTutorialLaunched(TutorialSchedulerInteractor.TutorialType tutorialType) {
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(2);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", logLevel, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(tutorialType.toString());
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.log.ConstantStringsLogger
    public void v(String str) {
        this.$$delegate_0.v(str);
    }

    @Override // com.android.systemui.log.ConstantStringsLogger
    public void w(String str) {
        this.$$delegate_0.w(str);
    }
}
