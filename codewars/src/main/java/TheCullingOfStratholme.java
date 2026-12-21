//public class TheCullingOfStratholme {
//    public static String purify(String s) {
//        char[] letras = s.toCharArray();
//        boolean[] borrar = new boolean[letras.length];
//
//        for (int i = 0; i < letras.length; i++) {
//            if (letras[i] == 'i' || letras[i] == 'I') {
//                borrar[i] = true;
//                if (i > 0 && letras[i - 1] != ' ') {
//                    borrar[i - 1] = true;
//                }
//                if (i < letras.length - 1 && letras[i + 1] != ' ') {
//                    borrar[i + 1] = true;
//                }
//            }
//        }
//
//        String resultado = "";
//
//        for (int i = 0; i < letras.length; i++) {
//            if (!borrar[i]){
//                resultado += letras[i];
//            }
//        }
//
//        resultado = resultado.trim().replaceAll(" +", " ");
//        return resultado;
//    }
//}

// interface TheCullingOfStratholme {
//  static String purify(String s) {
//    return s.replaceAll("\\w?[iI]+\\w?", "").replaceAll("\\s+", " ").trim();
//  }
//}



import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TheCullingOfStratholme  {
    public static String purify(String s) {
        System.out.println(s);
        char[] chars = s.toCharArray();
        List<Character> list = new ArrayList<>();
        List<Integer> borrar = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        List<Integer> aux = new ArrayList<>();
        for(char c : chars){
            list.add(c);
        }
        for(int i = 0; i < list.size(); i++){
            if(list.get(i)=='I'||list.get(i)=='i'){
                borrar.add(i);
                if(i+1 < list.size()){
                    if(list.get(i+1)!=' '){
                        borrar.add(i+1);
                    }

                }
                if(i != 0){
                    if (list.get(i-1)!=' '){
                        borrar.add(i-1);
                    }
                }
            }
        }
        borrar = borrar.stream().sorted().distinct().collect(Collectors.toList());
        for(int i = borrar.size()-1; i >= 0; i--){
            aux.add(borrar.get(i));
        }

        for(int j : aux){
            list.remove(j);
        }

        list.forEach(ch -> sb.append(ch));
        return sb.toString().replaceAll("[ ]+"," ").trim();

    }
}