/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTree;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;

/**
 *
 * @author Godwin
 */
public class MyEclipse {

    public static int windowsWidth() {
        int windowsWidth = 1200;
        return windowsWidth;
    }

    public static int windowsHeight() {
        int windowsHeight = 700;
        return windowsHeight;
    }

    public static void main(String[] args) throws UnsupportedLookAndFeelException {
        JFrame fenetre = new JFrame("Antigravity");
        int windowsWidth = windowsWidth();
        int windowsHeight = windowsHeight();
        fenetre.setSize(windowsWidth, windowsHeight);
        fenetre.setLocationRelativeTo(null);
        fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        UIManager.setLookAndFeel(new NimbusLookAndFeel());

        fenetre.add(barreDeMenu(), BorderLayout.NORTH);
        fenetre.add(studio(), BorderLayout.CENTER);
        fenetre.add(barreDesTaches(), BorderLayout.SOUTH);
        fenetre.add(barreDeVisualisation(), BorderLayout.EAST);
        fenetre.add(barreDeNavigation(), BorderLayout.WEST);

//        barreDeMenu.add(new JButton("Nouveau fichier"));
//        barreDeMenu.add(new JButton("Nouveau projet"));
//        barreDeMenu.add(new JButton("Enregistrer"));
//        barreDeMenu.add(new JButton("Enregistrer sous"));
//        barreDeMenu.add(new JButton("Ouvrir un fichier"));
//        barreDeMenu.add(new JButton("Ouvrir un dossier"));
//        barreDeMenu.add(new JTextField("Rechercher..."));
//        barreDeMenu.add(new JButton("Outils"));
//        barreDeMenu.add(new JButton("Aide"));
//        JButton outils = new JButton("Outils");
//        barreDeMenu.add(outils);
        fenetre.setVisible(true);
    }

    private static JPanel barreDeMenu() {
        JPanel panel = new JPanel();
        BorderLayout layout = new BorderLayout();
        panel.setLayout(layout);
        JPanel menu = new JPanel();

//        JFileChooser url = new JFileChooser();
        JCheckBox autoSave = new JCheckBox("Auto save      ");
        JLabel elt1 = new JLabel("Nouveau fichier      ");
        JLabel elt2 = new JLabel("Nouveau projet       ");
        JLabel elt3 = new JLabel("Enregistrer      ");
        JLabel elt4 = new JLabel("Enregistrer sous    ");
        JLabel elt5 = new JLabel("Ouvrir un fichier      ");
        JLabel elt6 = new JLabel("Ouvrir un dossier ");

        JLabel search = new JLabel(" Search ");
        JTextArea text = new JTextArea(" (Ctrl+I)", 1, 15);

        JPanel panelGauche = new JPanel();
        FlowLayout layout2 = new FlowLayout();
        panelGauche.setLayout(layout2);
        panelGauche.add(search);
        panelGauche.add(text);

        menu.add(autoSave);
        menu.add(elt1);
        menu.add(elt2);
        menu.add(elt3);
        menu.add(elt4);
        menu.add(elt5);
        menu.add(elt6);

        panel.add(menu, BorderLayout.WEST);
        panel.add(panelGauche, BorderLayout.EAST);

        return panel;
    }

    private static JPanel barreDesTaches() {
        JPanel panel = new JPanel();
        BorderLayout layout = new BorderLayout();
        Dimension dimension = new Dimension(windowsWidth(), 25);
        panel.setLayout(layout);
        panel.setPreferredSize(dimension);

        JPanel panneauGauche = new JPanel();
        JPanel panneauDroit = new JPanel();
        panneauGauche.setLayout(new FlowLayout());
        panneauDroit.setLayout(new FlowLayout());

        JPanel panneau = new JPanel();

        BorderLayout layout2 = new BorderLayout();
        panneau.setLayout(layout2);

        panneau.add(panneauDroit, BorderLayout.EAST);
        panneau.add(panneauGauche, BorderLayout.WEST);

        String date = "18/06/2026 - 17:39   ";
        JLabel heure = new JLabel(date);
        JLabel os = new JLabel("WINDOWS       ");
        JLabel doctype = new JLabel("Javascript       ");
        JLabel crlf = new JLabel("crlf      ");
        JLabel format = new JLabel("UTF-8       ");
        JLabel space = new JLabel("Space 4      ");
        JLabel CursorPosition = new JLabel("Lin 11, Col 8       ");

        JLabel extension = new JLabel("Chargement des extensions...       ");
        JLabel problem = new JLabel("Problems   |   ");
        JLabel output = new JLabel("Output  |   ");
        JLabel debug = new JLabel("Debug Console    |   ");
        JLabel terminal = new JLabel("Terminal + ");

        panneauDroit.add(CursorPosition);
        panneauDroit.add(space);
        panneauDroit.add(format);
        panneauDroit.add(crlf);
        panneauDroit.add(doctype);
        panneauDroit.add(os);
        panneauDroit.add(heure);

        panneauGauche.add(extension);
        panneauGauche.add(problem);
        panneauGauche.add(output);
        panneauGauche.add(debug);
        panneauGauche.add(terminal);

        panel.add(panneau);

        return panel;
    }

    private static JPanel barreDeNavigation() {
        JPanel panel = new JPanel();
        Dimension dimension = new Dimension(200, windowsHeight());
        BorderLayout layout = new BorderLayout();
        panel.setLayout(layout);
        panel.setPreferredSize(dimension);
        panel.setBackground(new Color(200, 200, 200));
        panel.setForeground(Color.BLACK);

        JTree arbre = new JTree();

//        JScrollPane scroll = new JScrollPane(arbre);
//        scroll.setPreferredSize(dimension);
        panel.add(arbre);
//        label.add(scroll, BorderLayout.WEST);

        return panel;
    }

    private static JPanel studio() {
        JPanel panel = new JPanel();
//        Dimension dimension = new Dimension(200, windowsHeight());
        BorderLayout layout = new BorderLayout();
        panel.setLayout(layout);
        JScrollPane scroll = new JScrollPane(new JTextArea(code()));
//        JTextArea editeur = new JTextArea();
        scroll.setBackground(new Color(220, 220, 220));
        scroll.setForeground(Color.BLACK);
//        editeur.setBackground(new Color(220, 220, 220));
//        editeur.setForeground(Color.BLACK);
//        editeur.setPreferredSize(dimension);

        JMenuBar onglets = new JMenuBar();
        onglets.setBackground(new Color(210, 210, 210));

        JButton onglet1 = new JButton("Login.jsx*            x");
        onglet1.setBackground(new Color(220, 220, 220));
        JButton onglet2 = new JButton("index.html             x");
        JButton onglet3 = new JButton("style.css              x");
        JButton onglet4 = new JButton("script.js              x");

        onglets.add(onglet1);
        onglets.add(onglet2);
        onglets.add(onglet3);
        onglets.add(onglet4);

        panel.add(scroll, BorderLayout.CENTER);
        panel.add(onglets, BorderLayout.NORTH);
        return panel;
    }

    private static JPanel barreDeVisualisation() {
        JPanel panel = new JPanel();
        GridLayout layout = new GridLayout(0, 1);
        panel.setLayout(layout);
        panel.setPreferredSize(new Dimension(150, 0));

        JButton elt1 = new JButton("Ask Claude code");
        JButton elt2 = new JButton("Ask Codex");
        JButton elt3 = new JButton("Ask Meta");
        JButton elt4 = new JButton("Ask Cascade");
        JButton elt5 = new JButton("Ask Gemini");
        JButton elt6 = new JButton("Ask Deepseek");

        panel.add(elt1);
        panel.add(elt2);
        panel.add(elt3);
        panel.add(elt4);
        panel.add(elt5);
        panel.add(elt6);

        return panel;
    }

    private static String code() {
        String jsx = """
                      import { useState } from 'react'
                      import { Link, useNavigate, useLocation } from 'react-router-dom'
                      import {
                        Eye, EyeOff, ArrowRight, Leaf, Link2, ShieldCheck, Globe,
                        Building2, Factory, Ship, Search,
                      } from 'lucide-react'
                      import { useAuth } from '../../hooks/useAuth'
                      
                      const ROLE_ROUTES = {
                        cooperative: '/cooperative',
                        processor:   '/processor',
                        exporter:    '/exporter',
                        verifier:    '/verifier',
                      }
                      
                      const DEMO_ACCOUNTS = [
                        {
                          label:       'Coop\u00e9rative',
                          email:       'cooperative@chaincacao.tg',
                          password:    'Demo1234!',
                          description: 'R\u00e9ception et gestion des lots agricoles',
                          Icon:        Building2,
                        },
                        {
                          label:       'Transformateur',
                          email:       'transformateur@chaincacao.tg',
                          password:    'Demo1234!',
                          description: 'Contr\u00f4le qualit\u00e9 et traitement des f\u00e8ves',
                          Icon:        Factory,
                        },
                        {
                          label:       'Exportateur',
                          email:       'exportateur@chaincacao.tg',
                          password:    'Demo1234!',
                          description: 'Certification EUDR et gestion des envois',
                          Icon:        Ship,
                        },
                        {
                          label:       'V\u00e9rificateur UE',
                          email:       'verificateur@chaincacao.tg',
                          password:    'Demo1234!',
                          description: 'Audit conformit\u00e9 blockchain & EUDR',
                          Icon:        Search,
                        },
                      ]
                      
                      const BRAND_FEATURES = [
                        { Icon: Leaf,        text: 'Tra\u00e7abilit\u00e9 de la parcelle \u00e0 l\\'export' },
                        { Icon: Link2,       text: 'Blockchain Polygon \u2014 donn\u00e9es immuables' },
                        { Icon: ShieldCheck, text: 'Conformit\u00e9 EUDR 2025 \u2014 acc\u00e8s march\u00e9 UE' },
                        { Icon: Globe,       text: '40 000 familles agricoles togolaises' },
                      ]
                      
                      function mapErrorToFR(error) {
                        const code = error?.code ?? ''
                        const msg  = error?.message ?? ''
                        if (code === 'invalid_credentials' || msg.includes('Invalid login credentials'))
                          return 'Email ou mot de passe incorrect.'
                        if (code === 'email_not_confirmed')
                          return 'Veuillez confirmer votre adresse email avant de vous connecter.'
                        if (code === 'too_many_requests')
                          return 'Trop de tentatives. R\u00e9essayez dans quelques minutes.'
                        return msg || 'Une erreur inattendue s\\'est produite.'
                      }
                      
                      export default function Login() {
                        const { signIn } = useAuth()
                        const navigate   = useNavigate()
                        const location   = useLocation()
                      
                        const [email, setEmail]           = useState('')
                        const [password, setPassword]     = useState('')
                        const [showPwd, setShowPwd]       = useState(false)
                        const [submitting, setSubmitting] = useState(false)
                        const [error, setError]           = useState(null)
                        const [mobileNote, setMobileNote] = useState(false)
                      
                        async function handleSubmit(e) {
                          e.preventDefault()
                          setError(null)
                          setSubmitting(true)
                      
                          const { error: signInError, role: resolvedRole } = await signIn(email, password)
                      
                          if (signInError) {
                            setError(mapErrorToFR(signInError))
                            setSubmitting(false)
                            return
                          }
                      
                          const from = location.state?.from?.pathname
                          navigate(from || ROLE_ROUTES[resolvedRole] || '/unauthorized', { replace: true })
                        }
                      
                        function fillDemo(account) {
                          setEmail(account.email)
                          setPassword(account.password)
                          setError(null)
                          setMobileNote(false)
                        }
                      
                        const inputClass =
                          'w-full px-4 py-3 border border-gray-light rounded-lg font-body text-sm text-text-dark ' +
                          'placeholder:text-gray-medium focus:outline-none focus:ring-2 focus:ring-cacao-green ' +
                          'focus:border-transparent transition-shadow bg-white'
                      
                        return (
                          <div className="min-h-screen flex">
                      
                            {/* \u2500\u2500 Panneau gauche \u2014 Identit\u00e9 de marque (desktop) \u2500\u2500\u2500 */}
                            <div className="hidden lg:flex lg:w-5/12 xl:w-2/5 flex-col relative overflow-hidden bg-cacao-green-dark">
                      
                              {/* D\u00e9cors g\u00e9om\u00e9triques */}
                              <div className="absolute -top-20 -left-20 w-72 h-72 rounded-full bg-cacao-green opacity-20 pointer-events-none" />
                              <div className="absolute top-1/3 -right-16 w-56 h-56 rounded-full bg-cacao-green-light opacity-10 pointer-events-none" />
                              <div className="absolute -bottom-24 -left-12 w-64 h-64 rounded-full bg-cacao-brown opacity-15 pointer-events-none" />
                      
                              <div className="relative z-10 flex flex-col h-full px-10 py-12">
                      
                                {/* Logo */}
                                <div className="flex items-center gap-2.5 shrink-0">
                                  <img
                                    src="/logo-chaincacao-sans-fond.png"
                                    alt="ChainCacao"
                                    className="h-9 w-auto"
                                    onError={(e) => { e.currentTarget.style.display = 'none' }}
                                  />
                                  <span className="font-sans font-bold text-lg text-white tracking-tight">ChainCacao</span>
                                </div>
                      
                                {/* Contenu central */}
                                <div className="my-auto py-12">
                      
                                  {/* Badge EUDR */}
                                  <div className="inline-flex items-center gap-2 mb-8 px-3 py-1.5 rounded-full bg-gold-premium/15 border border-gold-premium/30">
                                    <ShieldCheck size={13} className="text-gold-premium" />
                                    <span className="text-xs font-body font-semibold text-gold-premium tracking-wider uppercase">
                                      Conforme EUDR 2025
                                    </span>
                                  </div>
                      
                                  <h2 className="text-3xl xl:text-4xl font-sans font-bold text-white leading-snug mb-4">
                                    La technologie<br />
                                    au service<br />
                                    <span className="text-cacao-green-light">de la terre</span>
                                  </h2>
                      
                                  <p className="text-white/60 font-body text-sm leading-relaxed mb-10 max-w-xs">
                                    Tra\u00e7abilit\u00e9 blockchain des fili\u00e8res caf\u00e9-cacao togolaises.
                                    De la parcelle au march\u00e9 europ\u00e9en, en toute transparence.
                                  </p>
                      
                                  <ul className="space-y-4">
                                    {BRAND_FEATURES.map(({ Icon, text }) => (
                                      <li key={text} className="flex items-center gap-3">
                                        <span className="shrink-0 w-7 h-7 rounded-full bg-white/10 flex items-center justify-center">
                                          <Icon size={14} className="text-cacao-green-light" />
                                        </span>
                                        <span className="text-sm font-body text-white/75 leading-snug">{text}</span>
                                      </li>
                                    ))}
                                  </ul>
                                </div>
                      
                                {/* Pied de panneau */}
                                <div className="shrink-0">
                                  <div className="h-px w-full bg-white/10 mb-5" />
                                  <div className="flex items-center gap-2">
                                    <span className="w-1.5 h-1.5 rounded-full bg-chain-cyan-light animate-pulse shrink-0" />
                                    <p className="text-xs font-body text-white/40 leading-snug">
                                      Hackathon Miab\u00e9 2026 \u2014 \u00c9quipe TG-16 Shadow Garden
                                    </p>
                                  </div>
                                </div>
                      
                              </div>
                            </div>
                      
                            {/* \u2500\u2500 Panneau droit \u2014 Formulaire \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500 */}
                            <div className="flex-1 flex flex-col items-center justify-center bg-white px-6 py-12 sm:px-10 lg:px-12 xl:px-16 overflow-y-auto">
                      
                              {/* Logo mobile (cach\u00e9 sur desktop) */}
                              <div className="lg:hidden text-center mb-8 shrink-0">
                                <img
                                  src="/logo-chaincacao-sans-fond.png"
                                  alt="ChainCacao"
                                  className="h-12 mx-auto mb-2"
                                  onError={(e) => { e.currentTarget.style.display = 'none' }}
                                />
                                <span className="font-sans font-bold text-xl text-cacao-green-dark">ChainCacao</span>
                                <p className="mt-1 text-xs font-body text-gray-medium">La technologie au service de la terre</p>
                              </div>
                      
                              <div className="w-full max-w-sm">
                      
                                {/* En-t\u00eate formulaire */}
                                <div className="mb-7">
                                  <h1 className="text-2xl font-sans font-bold text-text-dark">Connexion</h1>
                                  <p className="mt-1 font-body text-sm text-gray-medium">
                                    Acc\u00e9dez \u00e0 votre espace ChainCacao
                                  </p>
                                </div>
                      
                                {/* Alerte erreur */}
                                {error && (
                                  <div
                                    className="mb-5 px-4 py-3 rounded-lg bg-error/10 border border-error/25 text-error text-sm font-body flex items-start gap-2"
                                    role="alert"
                                  >
                                    <span className="shrink-0 font-bold mt-px">!</span>
                                    <span>{error}</span>
                                  </div>
                                )}
                      
                                {/* Formulaire */}
                                <form onSubmit={handleSubmit} noValidate className="space-y-4">
                                  <div>
                                    <label htmlFor="email" className="block text-text-dark text-sm font-body font-medium mb-1.5">
                                      Adresse e-mail
                                    </label>
                                    <input
                                      id="email"
                                      type="email"
                                      required
                                      autoComplete="email"
                                      value={email}
                                      onChange={(e) => setEmail(e.target.value)}
                                      placeholder="vous@exemple.com"
                                      className={inputClass}
                                    />
                                  </div>
                      
                                  <div>
                                    <label htmlFor="password" className="block text-text-dark text-sm font-body font-medium mb-1.5">
                                      Mot de passe
                                    </label>
                                    <div className="relative">
                                      <input
                                        id="password"
                                        type={showPwd ? 'text' : 'password'}
                                        required
                                        autoComplete="current-password"
                                        value={password}
                                        onChange={(e) => setPassword(e.target.value)}
                                        placeholder="\u2022\u2022\u2022\u2022\u2022\u2022\u2022\u2022"
                                        className={`${inputClass} pr-12`}
                                      />
                                      <button
                                        type="button"
                                        onClick={() => setShowPwd((v) => !v)}
                                        aria-label={showPwd ? 'Masquer le mot de passe' : 'Afficher le mot de passe'}
                                        className="absolute right-3 top-1/2 -translate-y-1/2 text-gray-medium hover:text-cacao-green transition-colors"
                                      >
                                        {showPwd ? <EyeOff size={18} /> : <Eye size={18} />}
                                      </button>
                                    </div>
                                    <div className="mt-2 text-right">
                                      <a href="#" className="text-xs text-chain-cyan hover:text-chain-cyan-light font-body transition-colors">
                                        Mot de passe oubli\u00e9 ?
                                      </a>
                                    </div>
                                  </div>
                      
                                  <button
                                    type="submit"
                                    disabled={submitting}
                                    className="w-full py-3 mt-1 bg-cacao-green text-white font-sans font-semibold rounded-lg
                                               hover:bg-cacao-green-dark transition-colors disabled:opacity-60
                                               disabled:cursor-not-allowed flex items-center justify-center gap-2 text-sm shadow-sm"
                                  >
                                    {submitting ? (
                                      <span className="w-4 h-4 border-2 border-white border-t-transparent rounded-full animate-spin" aria-hidden="true" />
                                    ) : (
                                      <ArrowRight size={16} />
                                    )}
                                    Se connecter
                                  </button>
                                </form>
                      
                                {/* Lien inscription */}
                                <p className="mt-5 text-center text-sm font-body text-gray-medium">
                                  Pas encore de compte ?{' '}
                                  <Link to="/signup" className="text-cacao-green font-medium hover:underline">
                                    S'inscrire
                                  </Link>
                                </p>
                      
                                {/* S\u00e9parateur d\u00e9mo */}
                                <div className="mt-7 flex items-center gap-3">
                                  <span className="flex-1 h-px bg-gray-light" />
                                  <span className="text-xs font-body text-gray-medium whitespace-nowrap">
                                    Connexion d\u00e9mo hackathon
                                  </span>
                                  <span className="flex-1 h-px bg-gray-light" />
                                </div>
                      
                                {/* Boutons d\u00e9mo */}
                                <div className="mt-4 space-y-2">
                      
                                  {/* Producteur \u2014 renvoi mobile */}
                                  <button
                                    type="button"
                                    onClick={() => { setMobileNote(true); setError(null) }}
                                    className="w-full flex items-center gap-3 px-4 py-3 rounded-lg border border-gray-light
                                               hover:bg-cream hover:border-gray-medium transition-colors text-left group"
                                  >
                                    <span className="shrink-0 w-8 h-8 rounded-full bg-gray-light flex items-center justify-center group-hover:bg-gray-medium/20 transition-colors">
                                      <Leaf size={15} className="text-gray-medium" />
                                    </span>
                                    <div className="flex-1 min-w-0">
                                      <p className="text-sm font-body font-medium text-gray-text">Producteur</p>
                                      <p className="text-xs font-body text-gray-medium">Application mobile uniquement</p>
                                    </div>
                                    <span className="shrink-0 text-xs font-body font-medium bg-gray-light text-gray-medium px-2 py-0.5 rounded-full">
                                      Mobile
                                    </span>
                                  </button>
                      
                                  {mobileNote && (
                                    <p className="text-xs text-center text-cacao-brown font-body px-3 py-2.5 bg-gold-link/10 rounded-lg border border-gold-link/25">
                                      L'espace Producteur est disponible sur l'application mobile ChainCacao.
                                    </p>
                                  )}
                      
                                  {DEMO_ACCOUNTS.map((account) => (
                                    <button
                                      key={account.email}
                                      type="button"
                                      onClick={() => fillDemo(account)}
                                      className="w-full flex items-center gap-3 px-4 py-3 rounded-lg border border-cacao-green/20
                                                 hover:bg-cacao-green/5 hover:border-cacao-green/40 transition-colors text-left group"
                                    >
                                      <span className="shrink-0 w-8 h-8 rounded-full bg-cacao-green/10 flex items-center justify-center group-hover:bg-cacao-green/20 transition-colors">
                                        <account.Icon size={15} className="text-cacao-green" />
                                      </span>
                                      <div className="flex-1 min-w-0">
                                        <p className="text-sm font-body font-medium text-text-dark">{account.label}</p>
                                        <p className="text-xs font-body text-gray-medium leading-tight">{account.description}</p>
                                      </div>
                                      <ArrowRight size={14} className="shrink-0 text-cacao-green/30 group-hover:text-cacao-green transition-colors" />
                                    </button>
                                  ))}
                                </div>
                      
                              </div>
                            </div>
                          </div>
                        )
                      }""";
        return jsx;
    }

}
