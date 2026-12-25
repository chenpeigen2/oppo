package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyFrames {
    public static final HashMap sKeyMakers;
    public HashMap mFramesMap = new HashMap();

    static {
        HashMap map = new HashMap();
        sKeyMakers = map;
        try {
            Class[] clsArr = new Class[0];
            map.put("KeyAttribute", KeyAttributes.class.getConstructor(null));
            Class[] clsArr2 = new Class[0];
            map.put("KeyPosition", KeyPosition.class.getConstructor(null));
            Class[] clsArr3 = new Class[0];
            map.put("KeyCycle", KeyCycle.class.getConstructor(null));
            Class[] clsArr4 = new Class[0];
            map.put("KeyTimeCycle", KeyTimeCycle.class.getConstructor(null));
            Class[] clsArr5 = new Class[0];
            map.put("KeyTrigger", KeyTrigger.class.getConstructor(null));
        } catch (NoSuchMethodException e) {
            Log.e("KeyFrames", "unable to load", e);
        }
    }

    public KeyFrames(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int eventType;
        Key key;
        HashMap map;
        HashMap map2;
        Key keyTimeCycle;
        try {
            eventType = xmlPullParser.getEventType();
            key = null;
        } catch (IOException e) {
            Log.e("KeyFrames", "Error parsing XML resource", e);
            return;
        } catch (XmlPullParserException e2) {
            Log.e("KeyFrames", "Error parsing XML resource", e2);
            return;
        }
        while (eventType != 1) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (sKeyMakers.containsKey(name)) {
                    switch (name.hashCode()) {
                        case -300573030:
                            if (!name.equals("KeyTimeCycle")) {
                                throw new NullPointerException("Key " + name + " not found");
                            }
                            keyTimeCycle = new KeyTimeCycle();
                            keyTimeCycle.load(context, Xml.asAttributeSet(xmlPullParser));
                            addKey(keyTimeCycle);
                            key = keyTimeCycle;
                            break;
                        case -298435811:
                            if (!name.equals("KeyAttribute")) {
                                throw new NullPointerException("Key " + name + " not found");
                            }
                            keyTimeCycle = new KeyAttributes();
                            keyTimeCycle.load(context, Xml.asAttributeSet(xmlPullParser));
                            addKey(keyTimeCycle);
                            key = keyTimeCycle;
                            break;
                        case 540053991:
                            if (!name.equals("KeyCycle")) {
                                throw new NullPointerException("Key " + name + " not found");
                            }
                            keyTimeCycle = new KeyCycle();
                            keyTimeCycle.load(context, Xml.asAttributeSet(xmlPullParser));
                            addKey(keyTimeCycle);
                            key = keyTimeCycle;
                            break;
                        case 1153397896:
                            if (!name.equals("KeyPosition")) {
                                throw new NullPointerException("Key " + name + " not found");
                            }
                            keyTimeCycle = new KeyPosition();
                            keyTimeCycle.load(context, Xml.asAttributeSet(xmlPullParser));
                            addKey(keyTimeCycle);
                            key = keyTimeCycle;
                            break;
                        case 1308496505:
                            if (!name.equals("KeyTrigger")) {
                                throw new NullPointerException("Key " + name + " not found");
                            }
                            keyTimeCycle = new KeyTrigger();
                            keyTimeCycle.load(context, Xml.asAttributeSet(xmlPullParser));
                            addKey(keyTimeCycle);
                            key = keyTimeCycle;
                            break;
                        default:
                            throw new NullPointerException("Key " + name + " not found");
                    }
                    return;
                }
                if (name.equalsIgnoreCase("CustomAttribute")) {
                    if (key != null && (map2 = key.mCustomConstraints) != null) {
                        ConstraintAttribute.parse(context, xmlPullParser, map2);
                    }
                } else if (name.equalsIgnoreCase("CustomMethod") && key != null && (map = key.mCustomConstraints) != null) {
                    ConstraintAttribute.parse(context, xmlPullParser, map);
                }
            } else if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                return;
            }
            eventType = xmlPullParser.next();
        }
    }

    public final void addFrames(MotionController motionController) {
        ArrayList arrayList = (ArrayList) this.mFramesMap.get(Integer.valueOf(motionController.mId));
        if (arrayList != null) {
            motionController.mKeyList.addAll(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) this.mFramesMap.get(-1);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                Key key = (Key) obj;
                String str = ((ConstraintLayout.LayoutParams) motionController.mView.getLayoutParams()).constraintTag;
                String str2 = key.mTargetString;
                if ((str2 == null || str == null) ? false : str.matches(str2)) {
                    motionController.mKeyList.add(key);
                }
            }
        }
    }

    public final void addKey(Key key) {
        if (!this.mFramesMap.containsKey(Integer.valueOf(key.mTargetId))) {
            this.mFramesMap.put(Integer.valueOf(key.mTargetId), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) this.mFramesMap.get(Integer.valueOf(key.mTargetId));
        if (arrayList != null) {
            arrayList.add(key);
        }
    }

    public Set<Integer> getKeys() {
        return this.mFramesMap.keySet();
    }
}
