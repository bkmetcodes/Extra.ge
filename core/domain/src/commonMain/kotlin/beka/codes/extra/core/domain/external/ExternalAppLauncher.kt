package beka.codes.extra.core.domain.external

/** Opens [ExternalApp] if it is installed, otherwise its store page. Platform implementations live in `:shared`. */
interface ExternalAppLauncher {
    fun openOrStore(app: ExternalApp)
}
