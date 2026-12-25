package com.oplus.ovoiceskillservice.utils;

import android.content.Context;
import android.util.Log;
import com.oplus.ovoiceskillservice.Autowired;
import com.oplus.ovoiceskillservice.CardObserver;
import com.oplus.ovoiceskillservice.ISkillSession;
import com.oplus.ovoiceskillservice.RegAction;
import com.oplus.ovoiceskillservice.SkillActionListener;
import com.oplus.ovoiceskillservice.SkillActionListenerWrapper;
import com.oplus.ovoiceskillservice.SkillActions;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SkillActionUtils {
    private static final String TAG = "OVSS.SkillActionUtils";
    private static Map<String, SkillActionListener> skillActionListenerMap = new HashMap();
    private static Map<String, Map<String, Method>> skillRegActionMap = new HashMap();
    private static Map<String, Map<String, Method>> skillCardObserverMap = new HashMap();

    private static void autowiredContext(Object obj, Context context) throws IllegalAccessException, IllegalArgumentException {
        if (obj == null || context == null) {
            return;
        }
        try {
            Log.d(TAG, "autowiredContext class: " + obj.getClass());
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.isAnnotationPresent(Autowired.class) && field.getType().equals(Context.class)) {
                    field.setAccessible(true);
                    field.set(obj, context);
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Autowired error", e);
        }
    }

    public static SkillActionListener getActionListener(String str) {
        return skillActionListenerMap.get(str);
    }

    public static Map<String, SkillActionListener> getActionListenerMap() {
        return skillActionListenerMap;
    }

    public static Map<String, Method> getCardObserverMap(String str) {
        return skillCardObserverMap.get(str);
    }

    public static Method getRegAction(String str, String str2) {
        if (skillRegActionMap.get(str) != null) {
            return skillRegActionMap.get(str).get(str2);
        }
        return null;
    }

    public static Map<String, Method> getRegActionMap(String str) {
        return skillRegActionMap.get(str);
    }

    private static boolean isNeedClass(String str, String... strArr) {
        for (String str2 : strArr) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static void load(Context context) throws SecurityException {
        List<Class> listScanAllClass;
        Iterator<Class> it;
        Class<?>[] parameterTypes;
        int i;
        Context context2 = context;
        try {
            if (skillActionListenerMap.isEmpty() && (listScanAllClass = scanAllClass(context2, SkillActions.class)) != null) {
                if (listScanAllClass.isEmpty()) {
                    Log.d(TAG, "classes is empty");
                    return;
                }
                Iterator<Class> it2 = listScanAllClass.iterator();
                while (it2.hasNext()) {
                    Class next = it2.next();
                    SkillActions skillActions = (SkillActions) next.getAnnotation(SkillActions.class);
                    SkillActionListenerWrapper skillActionListenerWrapper = new SkillActionListenerWrapper((SkillActionListener) next.newInstance());
                    autowiredContext(skillActionListenerWrapper.getListener(), context2);
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    for (Method method : next.getDeclaredMethods()) {
                        int i2 = 1;
                        method.setAccessible(true);
                        Annotation[] annotations = method.getAnnotations();
                        int length = annotations.length;
                        int i3 = 0;
                        while (i3 < length) {
                            Annotation annotation = annotations[i3];
                            int i4 = i2;
                            if (annotation.annotationType().equals(RegAction.class)) {
                                Class<?>[] parameterTypes2 = method.getParameterTypes();
                                if (parameterTypes2 != null) {
                                    it = it2;
                                    if (parameterTypes2.length == 2 && parameterTypes2[0].equals(ISkillSession.class) && parameterTypes2[i4].equals(String.class)) {
                                        map.put(((RegAction) annotation).value(), method);
                                    }
                                } else {
                                    it = it2;
                                }
                            } else {
                                it = it2;
                                if (annotation.annotationType().equals(CardObserver.class) && (parameterTypes = method.getParameterTypes()) != null) {
                                    i = i4;
                                    if (parameterTypes.length >= i && parameterTypes[0].equals(ISkillSession.class)) {
                                        map2.put(((CardObserver) annotation).value(), method);
                                    }
                                }
                                i3++;
                                i2 = i;
                                it2 = it;
                            }
                            i = i4;
                            i3++;
                            i2 = i;
                            it2 = it;
                        }
                    }
                    Iterator<Class> it3 = it2;
                    skillActionListenerWrapper.setRegActions(map);
                    skillActionListenerWrapper.setCardObservers(map2);
                    skillActionListenerMap.put(skillActions.path(), skillActionListenerWrapper);
                    skillRegActionMap.put(skillActions.path(), map);
                    skillCardObserverMap.put(skillActions.path(), map2);
                    context2 = context;
                    it2 = it3;
                }
            }
        } catch (Exception unused) {
            Log.e(TAG, "SkillActionUtils.load error");
        }
    }

    private static List<Class> scanAllClass(Context context, Class cls) {
        Log.d(TAG, "packageName: " + context.getPackageName());
        ArrayList arrayList = new ArrayList();
        try {
            if (context.getPackageManager() == null) {
                return null;
            }
            String str = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).sourceDir;
            DexFile dexFile = new DexFile(str);
            PathClassLoader pathClassLoader = new PathClassLoader(str, context.getApplicationContext().getClassLoader());
            Enumeration<String> enumerationEntries = dexFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                String strNextElement = enumerationEntries.nextElement();
                if (isNeedClass(strNextElement, context.getPackageName())) {
                    Log.d(TAG, "element: " + strNextElement);
                    Class clsLoadClass = pathClassLoader.loadClass(strNextElement);
                    Log.d(TAG, "entryClass: " + clsLoadClass);
                    if (clsLoadClass != null) {
                        for (Annotation annotation : clsLoadClass.getAnnotations()) {
                            if (annotation.annotationType().equals(cls) && SkillActionListener.class.isAssignableFrom(clsLoadClass)) {
                                arrayList.add(clsLoadClass);
                            }
                        }
                    }
                }
            }
            return arrayList;
        } catch (Exception e) {
            Log.e(TAG, e.getMessage(), e);
            return arrayList;
        }
    }
}
