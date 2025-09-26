package pkg23630159_22;

public class ArbolBinario {

    static Herramienta Raiz;

    public ArbolBinario() {
        Raiz = null;
    }

    public void AgregarNodo(Herramienta nuevo) {
        if (Raiz == null) {
            Raiz = nuevo;
        } else {
            Herramienta Aux = Raiz;
            Herramienta Padre;

            while (true) {
                Padre = Aux;

                if (nuevo.Codigo < Aux.Codigo) {
                    Aux = Aux.Hhizquierdo;

                    if (Aux == null) {
                        Padre.Hhizquierdo = nuevo;
                        return;
                    }
                } else {
                    Aux = Aux.Hderecho;

                    if (Aux == null) {
                        Padre.Hderecho = nuevo;
                        return;
                    }
                }
            }
        }
    }

    public boolean Vacio() {
        return Raiz == null;
    }

    public void InOrden(Herramienta R, StringBuilder sb) {
        if (R != null) {
            InOrden(R.Hhizquierdo, sb);

            if (sb.length() == 0) {
                sb.append(String.format("%-10s %-20s %-12s %-10s %-25s\n", 
                        "Codigo", "Nombre", "Existencia", "Precio", "Especificacion"));
                sb.append("----------------------------------------------------------------------------------------------------------\n");
            }

            sb.append(String.format("%-10d %-20s %-12d %-10.2f %-25s\n",
                    R.Codigo, R.Nombre, R.Existencia, R.Precio, R.Especificacion));

            InOrden(R.Hderecho, sb);
        }
    }

    public void PreOrden(Herramienta R, StringBuilder sb, boolean Encabezado) {
        if (R != null) {
            if (Encabezado) {
                sb.append(String.format("%-10s %-20s %-12s %-10s %-25s\n",
                        "Codigo", "Nombre", "Existencia", "Precio", "Especificacion"));
                sb.append("----------------------------------------------------------------------------------------------------------\n");
            }

            sb.append(String.format("%-10d %-20s %-12d %-10.2f %-25s\n",
                    R.Codigo, R.Nombre, R.Existencia, R.Precio, R.Especificacion));

            PreOrden(R.Hhizquierdo, sb, false);
            PreOrden(R.Hderecho, sb, false);
        }
    }

    public void PostOrden(Herramienta R, StringBuilder sb) {
        if (R != null) {
            PostOrden(R.Hhizquierdo, sb);
            PostOrden(R.Hderecho, sb);

            if (sb.length() == 0) {
                sb.append(String.format("%-10s %-20s %-12s %-10s %-25s\n",
                        "Codigo", "Nombre", "Existencia", "Precio", "Especificacion"));
                sb.append("----------------------------------------------------------------------------------------------------------\n");
            }

            sb.append(String.format("%-10d %-20s %-12d %-10.2f %-25s\n",
                    R.Codigo, R.Nombre, R.Existencia, R.Precio, R.Especificacion));
        }
    }

    public Herramienta BuscarNodo(int codigo) {
        Herramienta aux = Raiz;

        while (aux != null) {
            if (codigo == aux.Codigo) {
                return aux;
            }

            if (codigo < aux.Codigo) {
                aux = aux.Hhizquierdo;
            } else {
                aux = aux.Hderecho;
            }
        }

        return null;
    }
    
    public boolean Eliminar(int d) {
        Herramienta aux = Raiz;
        Herramienta Padre = Raiz;
        boolean esHijoIzq = true;

        while (aux != null && aux.Codigo != d) {
            Padre = aux;
            if (d < aux.Codigo) {
                esHijoIzq = true;
                aux = aux.Hhizquierdo;
            } else {
                esHijoIzq = false;
                aux = aux.Hderecho;
            }
            if (aux == null) {
                return false;
            }
        }

        if (aux.Hhizquierdo == null && aux.Hderecho == null) {
            if (aux == Raiz) {
                Raiz = null;
            } else if (esHijoIzq) {
                Padre.Hhizquierdo = null;
            } else {
                Padre.Hderecho = null;
            }
        } else if (aux.Hderecho == null) {
            if (aux == Raiz) {
                Raiz = aux.Hhizquierdo;
            } else if (esHijoIzq) {
                Padre.Hhizquierdo = aux.Hhizquierdo;
            } else {
                Padre.Hderecho = aux.Hhizquierdo;
            }
        } else if (aux.Hhizquierdo == null) {
            if (aux == Raiz) {
                Raiz = aux.Hderecho;
            } else if (esHijoIzq) {
                Padre.Hhizquierdo = aux.Hderecho;
            } else {
                Padre.Hderecho = aux.Hderecho;
            }
        } else {
            Herramienta reemplazo = Reemplazar(aux);
            if (aux == Raiz) {
                Raiz = reemplazo;
            } else if (esHijoIzq) {
                Padre.Hhizquierdo = reemplazo;
            } else {
                Padre.Hderecho = reemplazo;
            }
            reemplazo.Hhizquierdo = aux.Hhizquierdo;
        }

        return true;
    }

    public Herramienta Reemplazar(Herramienta Reemp) {
        Herramienta ReempOadre = Reemp;
        Herramienta Reemplazo = Reemp;
        Herramienta Aux = Reemp.Hderecho;

        while (Aux != null) {
            ReempOadre = Reemplazo;
            Reemplazo = Aux;
            Aux = Aux.Hhizquierdo;
        }

        if (Reemplazo != Reemp.Hderecho) {
            ReempOadre.Hhizquierdo = Reemplazo.Hderecho;
            Reemplazo.Hderecho = Reemp.Hderecho;
        }

        return Reemplazo;
    }

}