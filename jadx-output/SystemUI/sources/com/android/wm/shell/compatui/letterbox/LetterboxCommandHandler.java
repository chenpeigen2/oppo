package com.android.wm.shell.compatui.letterbox;

import android.content.Context;
import android.graphics.Color;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class LetterboxCommandHandler implements ShellCommandHandler.ShellCommandActionHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "LetterboxCommandHandler";
    private final Context context;
    private final LetterboxConfiguration letterboxConfiguration;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.compatui.letterbox.LetterboxCommandHandler$onSingleParamCommand$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17951 extends FunctionReferenceImpl implements Function1 {
        public C17951(Object obj) {
            super(1, obj, LetterboxCommandHandler.class, "strToColor", "strToColor(Ljava/lang/String;)Landroid/graphics/Color;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Color invoke(String str) {
            return ((LetterboxCommandHandler) this.receiver).strToColor(str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.compatui.letterbox.LetterboxCommandHandler$onSingleParamCommand$4, reason: invalid class name */
    /* loaded from: classes7.dex */
    final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1 {
        public AnonymousClass4(Object obj) {
            super(1, obj, LetterboxCommandHandler.class, "nameToColorId", "nameToColorId(Ljava/lang/String;)Ljava/lang/Integer;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Integer invoke(String str) {
            return ((LetterboxCommandHandler) this.receiver).nameToColorId(str);
        }
    }

    public LetterboxCommandHandler(Context context, ShellInit shellInit, final ShellCommandHandler shellCommandHandler, LetterboxConfiguration letterboxConfiguration) {
        this.context = context;
        this.letterboxConfiguration = letterboxConfiguration;
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, Bundler$$ExternalSyntheticOutline0.m(TAG, ": Initializing LetterboxCommandHandler"), new Object[0]);
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.compatui.letterbox.LetterboxCommandHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                ShellCommandHandler shellCommandHandler2 = shellCommandHandler;
                LetterboxCommandHandler letterboxCommandHandler = this;
                shellCommandHandler2.addCommandCallback("letterbox", letterboxCommandHandler, letterboxCommandHandler);
            }
        }, this);
    }

    private final <T> boolean invokeWhenValid(PrintWriter printWriter, String str, Function1 function1, Function1 function12, Function1 function13) {
        Object objInvoke = function1.invoke(str);
        if (objInvoke != null) {
            function12.invoke(objInvoke);
            return true;
        }
        printWriter.println((String) function13.invoke(str));
        return false;
    }

    public static /* synthetic */ boolean invokeWhenValid$default(LetterboxCommandHandler letterboxCommandHandler, PrintWriter printWriter, String str, Function1 function1, Function1 function12, Function1 function13, int i, Object obj) {
        if ((i & 16) != 0) {
            function13 = new LetterboxCommandHandler$$ExternalSyntheticLambda2(0);
        }
        return letterboxCommandHandler.invokeWhenValid(printWriter, str, function1, function12, function13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invokeWhenValid$lambda$16(String str) {
        return Bundler$$ExternalSyntheticOutline0.m(" Wrong input value: ", str, ".");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer nameToColorId(String str) {
        try {
            return Integer.valueOf(this.context.getResources().getIdentifier(str, LauncherMessenger.KEY_COLOR, "com.android.internal"));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean onNoParamsCommand(java.lang.String r4, java.io.PrintWriter r5) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            r1 = 1
            r2 = 0
            switch(r0) {
                case -2064669968: goto La5;
                case -39374981: goto L9a;
                case 583595847: goto L74;
                case 1174221690: goto L65;
                case 1204019263: goto L5a;
                case 1287124693: goto L3d;
                case 1427417672: goto L2d;
                case 1427509640: goto L22;
                case 1473433767: goto L17;
                case 2098557588: goto Lb;
                default: goto L9;
            }
        L9:
            goto Lae
        Lb:
            java.lang.String r3 = "wallpaperBlurRadiusReset"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L16
            goto Lae
        L16:
            return r2
        L17:
            java.lang.String r3 = "backgroundTypeReset"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L21
            goto Lae
        L21:
            return r2
        L22:
            java.lang.String r3 = "backgroundType"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L2c
            goto Lae
        L2c:
            return r2
        L2d:
            java.lang.String r0 = "cornerRadiusReset"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L37
            goto Lae
        L37:
            com.android.wm.shell.compatui.letterbox.LetterboxConfiguration r3 = r3.letterboxConfiguration
            r3.resetLetterboxActivityCornersRadius()
            return r1
        L3d:
            java.lang.String r0 = "backgroundColor"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L46
            goto Lae
        L46:
            com.android.wm.shell.compatui.letterbox.LetterboxConfiguration r3 = r3.letterboxConfiguration
            android.graphics.Color r3 = r3.getLetterboxBackgroundColor()
            int r3 = r3.toArgb()
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            java.lang.String r4 = "    Background color: "
            com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1.m(r4, r3, r5)
            return r1
        L5a:
            java.lang.String r3 = "wallpaperDarkScrimAlphaReset"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L64
            goto Lae
        L64:
            return r2
        L65:
            java.lang.String r0 = "backgroundColorReset"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L6e
            goto Lae
        L6e:
            com.android.wm.shell.compatui.letterbox.LetterboxConfiguration r3 = r3.letterboxConfiguration
            r3.resetLetterboxBackgroundColor()
            return r1
        L74:
            java.lang.String r0 = "cornerRadius"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L7d
            goto Lae
        L7d:
            com.android.wm.shell.compatui.letterbox.LetterboxConfiguration r3 = r3.letterboxConfiguration
            int r3 = r3.getLetterboxActivityCornersRadius()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "    Rounded corners radius: "
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r3 = " px."
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r5.println(r3)
            return r1
        L9a:
            java.lang.String r3 = "wallpaperBlurRadius"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto La4
            goto Lae
        La4:
            return r2
        La5:
            java.lang.String r3 = "wallpaperDarkScrimAlpha"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lb7
        Lae:
            java.lang.String r3 = "Invalid command: "
            java.lang.String r3 = r3.concat(r4)
            r5.println(r3)
        Lb7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.compatui.letterbox.LetterboxCommandHandler.onNoParamsCommand(java.lang.String, java.io.PrintWriter):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final boolean onSingleParamCommand(String str, String str2, PrintWriter printWriter) {
        String str3;
        boolean z;
        PrintWriter printWriter2;
        PrintWriter printWriter3;
        int i = 0;
        switch (str.hashCode()) {
            case -2064669968:
                str3 = str2;
                z = false;
                printWriter2 = printWriter;
                if (!str.equals("wallpaperDarkScrimAlpha")) {
                    ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command: ", str3, printWriter2);
                }
                return z;
            case -1260881405:
                str3 = str2;
                printWriter3 = printWriter;
                if (str.equals("backgroundColorResource")) {
                    Function1 anonymousClass4 = new AnonymousClass4(this);
                    LetterboxCommandHandler$$ExternalSyntheticLambda3 letterboxCommandHandler$$ExternalSyntheticLambda3 = new LetterboxCommandHandler$$ExternalSyntheticLambda3(1);
                    letterboxCommandHandler$$ExternalSyntheticLambda3.f$0 = this;
                    VarHandle.storeStoreFence();
                    return invokeWhenValid(printWriter3, str3, anonymousClass4, letterboxCommandHandler$$ExternalSyntheticLambda3, new LetterboxCommandHandler$$ExternalSyntheticLambda2(4));
                }
                z = false;
                printWriter2 = printWriter3;
                ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command: ", str3, printWriter2);
                return z;
            case -39374981:
                str3 = str2;
                printWriter3 = printWriter;
                if (str.equals("wallpaperBlurRadius")) {
                    return false;
                }
                z = false;
                printWriter2 = printWriter3;
                ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command: ", str3, printWriter2);
                return z;
            case 583595847:
                str3 = str2;
                printWriter3 = printWriter;
                if (str.equals(SurfaceAnimValueHolder.PROPERTY_CORNER_RADIUS)) {
                    Function1 function1StrToInt = strToInt(new LetterboxCommandHandler$$ExternalSyntheticLambda2(5));
                    LetterboxCommandHandler$$ExternalSyntheticLambda3 letterboxCommandHandler$$ExternalSyntheticLambda32 = new LetterboxCommandHandler$$ExternalSyntheticLambda3(2);
                    letterboxCommandHandler$$ExternalSyntheticLambda32.f$0 = this;
                    VarHandle.storeStoreFence();
                    return invokeWhenValid(printWriter3, str3, function1StrToInt, letterboxCommandHandler$$ExternalSyntheticLambda32, new LetterboxCommandHandler$$ExternalSyntheticLambda2(6));
                }
                z = false;
                printWriter2 = printWriter3;
                ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command: ", str3, printWriter2);
                return z;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    Function1 c17951 = new C17951(this);
                    LetterboxCommandHandler$$ExternalSyntheticLambda3 letterboxCommandHandler$$ExternalSyntheticLambda33 = new LetterboxCommandHandler$$ExternalSyntheticLambda3(i);
                    letterboxCommandHandler$$ExternalSyntheticLambda33.f$0 = this;
                    VarHandle.storeStoreFence();
                    return invokeWhenValid(printWriter, str2, c17951, letterboxCommandHandler$$ExternalSyntheticLambda33, new LetterboxCommandHandler$$ExternalSyntheticLambda2(3));
                }
                str3 = str2;
                z = false;
                printWriter2 = printWriter;
                ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command: ", str3, printWriter2);
                return z;
            case 1427509640:
                if (str.equals("backgroundType")) {
                    return false;
                }
                str3 = str2;
                z = false;
                printWriter2 = printWriter;
                ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command: ", str3, printWriter2);
                return z;
            default:
                str3 = str2;
                z = false;
                printWriter2 = printWriter;
                ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command: ", str3, printWriter2);
                return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSingleParamCommand$lambda$0(LetterboxCommandHandler letterboxCommandHandler, Color color) {
        letterboxCommandHandler.letterboxConfiguration.setLetterboxBackgroundColor(color);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onSingleParamCommand$lambda$1(String str) {
        return Bundler$$ExternalSyntheticOutline0.m(str, " is not a valid color.");
    }

    private static final boolean onSingleParamCommand$lambda$10(int i) {
        return i >= 0;
    }

    private static final Unit onSingleParamCommand$lambda$11(LetterboxCommandHandler letterboxCommandHandler, int i) {
        letterboxCommandHandler.letterboxConfiguration.setLetterboxBackgroundWallpaperBlurRadiusPx(i);
        return Unit.INSTANCE;
    }

    private static final boolean onSingleParamCommand$lambda$13(float f) {
        return f >= 0.0f && f < 1.0f;
    }

    private static final Unit onSingleParamCommand$lambda$14(LetterboxCommandHandler letterboxCommandHandler, float f) {
        letterboxCommandHandler.letterboxConfiguration.setLetterboxBackgroundWallpaperDarkScrimAlpha(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSingleParamCommand$lambda$2(LetterboxCommandHandler letterboxCommandHandler, int i) {
        letterboxCommandHandler.letterboxConfiguration.setLetterboxBackgroundColorResourceId(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onSingleParamCommand$lambda$3(String str) {
        return Bundler$$ExternalSyntheticOutline0.m(str, " is not a valid resource. Color in '@android:color/resource_name' format should be provided as an argument.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onSingleParamCommand$lambda$4(int i) {
        return i >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSingleParamCommand$lambda$5(LetterboxCommandHandler letterboxCommandHandler, int i) {
        letterboxCommandHandler.letterboxConfiguration.setLetterboxActivityCornersRadius(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onSingleParamCommand$lambda$6(String str) {
        return Bundler$$ExternalSyntheticOutline0.m(str, " is not a valid radius. It must be an integer >= 0.");
    }

    private static final Unit onSingleParamCommand$lambda$8(LetterboxCommandHandler letterboxCommandHandler, int i) {
        letterboxCommandHandler.letterboxConfiguration.setLetterboxBackgroundType(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Color strToColor(String str) {
        try {
            return Color.valueOf(Color.parseColor(str));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    private final Function1 strToFloat(Function1 function1) {
        LetterboxCommandHandler$$ExternalSyntheticLambda0 letterboxCommandHandler$$ExternalSyntheticLambda0 = new LetterboxCommandHandler$$ExternalSyntheticLambda0(1);
        letterboxCommandHandler$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        return letterboxCommandHandler$$ExternalSyntheticLambda0;
    }

    public static /* synthetic */ Function1 strToFloat$default(LetterboxCommandHandler letterboxCommandHandler, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new LetterboxCommandHandler$$ExternalSyntheticLambda2(1);
        }
        return letterboxCommandHandler.strToFloat(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean strToFloat$lambda$20(float f) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float strToFloat$lambda$21(Function1 function1, String str) throws NumberFormatException {
        try {
            float f = Float.parseFloat(str);
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                return Float.valueOf(f);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    private final Function1 strToInt(Function1 function1) {
        LetterboxCommandHandler$$ExternalSyntheticLambda0 letterboxCommandHandler$$ExternalSyntheticLambda0 = new LetterboxCommandHandler$$ExternalSyntheticLambda0(0);
        letterboxCommandHandler$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        return letterboxCommandHandler$$ExternalSyntheticLambda0;
    }

    public static /* synthetic */ Function1 strToInt$default(LetterboxCommandHandler letterboxCommandHandler, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new LetterboxCommandHandler$$ExternalSyntheticLambda2(2);
        }
        return letterboxCommandHandler.strToInt(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean strToInt$lambda$18(int i) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer strToInt$lambda$19(Function1 function1, String str) throws NumberFormatException {
        try {
            int i = Integer.parseInt(str);
            if (((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                return Integer.valueOf(i);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public boolean onShellCommand(String[] strArr, PrintWriter printWriter) {
        if (strArr == null || printWriter == null) {
            printWriter.getClass();
            printWriter.println("Missing arguments.");
            return false;
        }
        int length = strArr.length;
        if (length == 1) {
            return onNoParamsCommand(strArr[0], printWriter);
        }
        if (length == 2) {
            return onSingleParamCommand(strArr[0], strArr[1], printWriter);
        }
        ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command: ", strArr[0], printWriter);
        return false;
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public void printShellCommandHelp(PrintWriter printWriter, String str) {
        if (printWriter != null) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("\n                    ", str, " backgroundColor color\"\n                    ", str, "      Color of letterbox which is to be used when letterbox background\n                    ");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str, "      type is 'solid-color'. See Color#parseColor for allowed color\n                    ", str, "      formats (#RRGGBB and some colors by name, e.g. magenta or olive).\n                    ");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str, " backgroundColorResource resource_name\"\n                    ", str, "      Color resource name of letterbox background which is used when\n                    ");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str, "      background type is 'solid-color'. Parameter is a color resource\n                    ", str, "      name, for example, @android:color/system_accent2_50.\n                    ");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str, " backgroundColorReset\"\n                    ", str, "      Resets the background color to the default value.\"\n                    ");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str, " cornerRadius\"\n                    ", str, "      Corners radius (in pixels) for activities in the letterbox mode.\"\n                    ");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str, "      If cornerRadius < 0, it will be ignored and corners of the\"\n                    ", str, "      activity won't be rounded.\"\n                    ");
            sbM.append(str);
            sbM.append(" cornerRadiusReset\"\n                    ");
            sbM.append(str);
            sbM.append("      Resets the rounded corners radius to the default value.\"\n                ");
            printWriter.println(StringsKt__IndentKt.trimIndent(sbM.toString()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getTAG$annotations() {
        }

        private Companion() {
        }
    }
}
